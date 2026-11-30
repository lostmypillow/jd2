import { linkGrabberApi } from "../api";
import { useRef, useState } from "react";
import { useNavigate } from '@tanstack/react-router'
export function Add() {
  const [rawLinks, setRawLinks] = useState<string>("");
  // const [autoStart, setAutoStart] = useState<boolean>(false);
  const textareaRef = useRef<HTMLTextAreaElement>(null);
    const [isCollecting, setIsCollecting] = useState<boolean>(false);

  // async function handlePasteClick() {
  //   try {
  //     const text = await navigator.clipboard.readText();
  //     if (!text) return;
  //     setRawLinks((prev) => (prev ? `${prev}\n${text}` : text));
  //     textareaRef.current?.focus();
  //   } catch {
  //     textareaRef.current?.focus();
  //   }
  // }
  const navigate = useNavigate()
  async function handleAddLink() {
      await linkGrabberApi.addLinks({
          links: rawLinks,
      });
      console.log(`Added link ${rawLinks}, now navigating to collector`)
      while (await linkGrabberApi.isCollecting()) {
          setIsCollecting(true)
      }
      setIsCollecting(false)
      await navigate({
          to: '/collector'
      })

  }

  return (
    <div
      style={{
        display: "flex",
        flexDirection: "column",
        height: "100%",
        gap: "12px",
      }}
    >


      <div
        id="here"
        style={{
          display: "flex",
          flexDirection: "column",
          flex: 1,
          minHeight: "200px",
          gap: "4px",
        }}
      >
        <div
          className="field textarea border"
          style={{
            display: "flex",
            flex: 1,
            minHeight: "120px",
            blockSize: "auto",
            margin: 0,
          }}
        >
          <textarea
            ref={textareaRef}
            value={rawLinks}
            onChange={(e) => setRawLinks(e.target.value)}
            aria-label="empty textarea"
            placeholder="Enter download rawLinks here"
            style={{
              width: "100%",
              height: "100%",
              flex: 1,
              minHeight: 0,
              maxBlockSize: "none",
              fieldSizing: "fixed",
              resize: "none",
            }}
          />
        </div>
      </div>
        <div
            id="add-buttons"
            style={{
                display: "flex",
                flexDirection: "row",
                alignItems: "center",
                gap: "8px",
                width: "100%",
                padding: "1ch",
                flexShrink: 0,
            }}
        >
            {/*<label className="checkbox">*/}
            {/*    <input*/}
            {/*        type="checkbox"*/}
            {/*        checked={autoStart}*/}
            {/*        onChange={(event: React.ChangeEvent<HTMLInputElement>) =>*/}
            {/*            setAutoStart(event.target.checked)*/}
            {/*        }*/}
            {/*    />*/}
            {/*    <span>Autostart</span>*/}
            {/*</label>*/}

            {/*<button*/}
            {/*    type="button"*/}
            {/*    className="circle transparent s"*/}
            {/*    aria-label="Paste Links"*/}
            {/*    onClick={handlePasteClick}*/}
            {/*>*/}
            {/*    <i>content_paste</i>*/}
            {/*</button>*/}

            {/*<button*/}
            {/*    type="button"*/}
            {/*    className="border m l"*/}
            {/*    style={{ flex: 1, whiteSpace: "nowrap" }}*/}
            {/*    onClick={handlePasteClick}*/}
            {/*>*/}
            {/*    <i>content_paste</i>*/}
            {/*    <span>Paste Links</span>*/}
            {/*</button>*/}

            <button
                type="button"
                style={{ flex: 1, whiteSpace: "nowrap" }}
                onClick={handleAddLink}

            >
                { isCollecting ? (
                <>
                    <progress className="circle small"></progress>
                    <span>Sending...</span>
                </>
                ) : (<> <i>playlist_add</i>
                <span>Send</span></>)}
            </button>
        </div>
    </div>
  );
}

