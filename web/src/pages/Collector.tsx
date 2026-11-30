import { linkGrabberApi, type CrawledLink } from "../api";
import {useState} from "react";
import {usePolling} from "../lib/usePolling";
import {formatBytes} from "../lib/formatBytes.ts";
export function Collector() {

  const [linkgrabberList, setLinkgrabberList] = useState<CrawledLink[]>([]);




  async function movetoDownloadList(uuid: string | number | null | undefined) {
      console.log(`Move UUID ${uuid} to download list`)
      if (typeof uuid == 'number') {await linkGrabberApi.moveToDownloadlist({linkIds: [uuid]})
      setLinkgrabberList(await linkGrabberApi.queryLinks())}


  }

    usePolling(async (isCancelled) => {
        const links = await linkGrabberApi.queryLinks();
        if (!isCancelled()) {
            setLinkgrabberList(links);
        }
    }, 1000);

  async function handleClearAll() {
      await linkGrabberApi.clearList();
      setLinkgrabberList(await linkGrabberApi.queryLinks())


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
              style={{
                  display: "flex",
                  flexDirection: "column",
                  flex: "1 0 auto",
                  gap: "8px",
              }}
          >

   <button onClick={handleClearAll}>Clear All</button>
              <ul className="list border" style={{ flex: "none" }}>
                  {linkgrabberList.map((x, i) => (
                      <li key={x.uuid ?? i}>

                          <div className="max" style={{ minWidth: 0 }}>
                              <h6 className="small truncate">{x.name}</h6>
                              <div>{formatBytes(x.bytesTotal? x.bytesTotal: 0)}</div>
                          </div>
                          <button onClick={()=> movetoDownloadList(x.uuid)} type="button" className="circle transparent">
                              <i>download</i>
                          </button>
                      </li>
                  ))}
              </ul>
          </div>
      </div>
  );
}
