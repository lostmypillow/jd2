import { useEffect, useRef } from "react";

/** Polls `callback` every `intervalMs` after each run finishes, pausing when the tab is hidden. */
export function usePolling(
  callback: (isCancelled: () => boolean) => Promise<void>,
  intervalMs = 1000,
) {
  const callbackRef = useRef(callback);

  useEffect(() => {
    callbackRef.current = callback;
  });

  useEffect(() => {
    let cancelled = false;
    let timerId: number | undefined;

    async function tick() {
      if (cancelled || document.hidden) return;
      try {
        await callbackRef.current(() => cancelled);
      } finally {
        if (!cancelled && !document.hidden) {
          timerId = window.setTimeout(tick, intervalMs);
        }
      }
    }

    function handleVisibilityChange() {
      window.clearTimeout(timerId);
      if (!document.hidden && !cancelled) {
        void tick();
      }
    }

    void tick();
    document.addEventListener("visibilitychange", handleVisibilityChange);

    return () => {
      cancelled = true;
      window.clearTimeout(timerId);
      document.removeEventListener("visibilitychange", handleVisibilityChange);
    };
  }, [intervalMs]);
}

