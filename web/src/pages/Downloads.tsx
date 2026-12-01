import { type DownloadLink} from "../api";
import {downloadsV2Api} from "../api";
import {type CSSProperties, useState} from "react";
import {usePolling} from "../lib/usePolling";
import {formatBytes} from "../lib/formatBytes.ts";

export function Downloads() {
    const [downloadsList, setDownloadsList] = useState<DownloadLink[]>([])

    async function clearAll() {
        await downloadsV2Api.cleanup({deleteFiles: true})
        setDownloadsList(await downloadsV2Api.queryLinks());
    }

    usePolling(async (isCancelled) => {
        const links = await downloadsV2Api.queryLinks();
        if (!isCancelled()) {
            setDownloadsList(links);
        }
    }, 1000);
  return (
    <>
        <div
            style={{
                display: "flex",
                flexDirection: "column",
                height: "100%",
                gap: "12px",
            }}
        >
            <div
                style={{
                    display: "flex",
                    flexDirection: "column",
                    flex: "1 0 auto",
                    gap: "8px",
                }}
            >
                {/*<div>*/}
                {/*    <button type="button" onClick={handleGetLinkGrabber}>*/}
                {/*        Get*/}
                {/*    </button>*/}
                {/*</div>*/}
                <button onClick={clearAll}>Clear All</button>
                <ul className="list border" style={{ flex: "none" }}>
                    {downloadsList.map((x, i) => {
                        const progress = x.bytesTotal
                            ? Math.min(100, Math.max(0, ((x.bytesLoaded ?? 0) / x.bytesTotal) * 100))
                            : 0;
                        return (
                        <li key={x.uuid ?? i}>

                            <div className="max" style={{ minWidth: 0 }}>
                                <h6 className="small truncate">{x.name}</h6>
                                <div>{`${formatBytes(x.bytesLoaded)} / ${formatBytes(x.bytesTotal)}`}</div>

                            </div>
                            {/*<button onClick={movetoDownloadList(x.uuid)} type="button" className="circle transparent">*/}
                            {/*    <i>download</i>*/}
                            {/*</button>*/}
                            {progress >= 100 ? (
                                <i>download_done</i>
                            ) : (
                                <progress
                                    className="circle"
                                    value={progress}
                                    max="100"
                                    style={{ "--_value": progress } as CSSProperties}
                                ></progress>
                            )}
                        </li>
                        );
                    })}
                </ul>
            </div>
        </div>
          {/*{[downloadsV2Group, downloadControllerGroup].map((group) => (*/}
          {/*  <section key={group.name}>*/}
          {/*    <h2>*/}
          {/*      {group.name} (<code>{group.basePath}</code>)*/}
          {/*    </h2>*/}
          {/*    {group.endpoints.map((ep) => (*/}
          {/*      <EndpointCard key={ep} endpoint={ep} />*/}
          {/*    ))}*/}
          {/*  </section>*/}
          {/*))}*/}
        </>
  )
}

