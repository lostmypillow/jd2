import { linkGrabberApi, type CrawledLink } from "../api";
import { useState } from "react";
export function Collector() {
  const [isCollecting, setIsCollecting] = useState<boolean>(false);

  const [linkgrabberList, setLinkgrabberList] = useState<CrawledLink[]>(
      [
          {
      availability: 'ONLINE',
      bytesTotal: 352,
      comment: 'some comment',
      downloadPassword: null,
      enabled: true,
      host: 'some host',
      name: 'some name',
      packageUUID: 'e23423423423',
      priority: 'DEFAULT',
      url: 'https://example.com',
      uuid: '32342323f2',
      variant: null,
      variants:false,
      infoMap: null,
      uniqueID: 1231231
  },
          {
              availability: 'OFFLINE',
              bytesTotal: 352,
              comment: '2 comment',
              downloadPassword: null,
              enabled: true,
              host: '2 host',
              name: '2 name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },
          {
              availability: 'ONLINE',
              bytesTotal: 352,
              comment: 'some comment',
              downloadPassword: null,
              enabled: true,
              host: 'some host',
              name: 'some name',
              packageUUID: 'e23423423423',
              priority: 'DEFAULT',
              url: 'https://example.com',
              uuid: '32342323f2',
              variant: null,
              variants:false,
              infoMap: null,
              uniqueID: 1231231
          },{
          availability: 'ONLINE',
          bytesTotal: 352,
          comment: 'some comment',
          downloadPassword: null,
          enabled: true,
          host: 'some host',
          name: 'some name',
          packageUUID: 'e23423423423',
          priority: 'DEFAULT',
          url: 'https://example.com',
          uuid: '32342323f2',
          variant: null,
          variants:false,
          infoMap: null,
          uniqueID: 1231231
      },{
          availability: 'ONLINE',
          bytesTotal: 352,
          comment: 'some comment',
          downloadPassword: null,
          enabled: true,
          host: 'some host',
          name: 'some name',
          packageUUID: 'e23423423423',
          priority: 'DEFAULT',
          url: 'https://example.com',
          uuid: '32342323f2',
          variant: null,
          variants:false,
          infoMap: null,
          uniqueID: 1231231
      },{
          availability: 'ONLINE',
          bytesTotal: 352,
          comment: 'some comment',
          downloadPassword: null,
          enabled: true,
          host: 'some host',
          name: 'some name',
          packageUUID: 'e23423423423',
          priority: 'DEFAULT',
          url: 'https://example.com',
          uuid: '32342323f2',
          variant: null,
          variants:false,
          infoMap: null,
          uniqueID: 1231231
      },{
          availability: 'ONLINE',
          bytesTotal: 352,
          comment: 'some comment',
          downloadPassword: null,
          enabled: true,
          host: 'some host',
          name: 'some name',
          packageUUID: 'e23423423423',
          priority: 'DEFAULT',
          url: 'https://example.com',
          uuid: '32342323f2',
          variant: null,
          variants:false,
          infoMap: null,
          uniqueID: 1231231
      },{
          availability: 'ONLINE',
          bytesTotal: 352,
          comment: 'some comment',
          downloadPassword: null,
          enabled: true,
          host: 'some host',
          name: 'some name',
          packageUUID: 'e23423423423',
          priority: 'DEFAULT',
          url: 'https://example.com',
          uuid: '32342323f2',
          variant: null,
          variants:false,
          infoMap: null,
          uniqueID: 1231231
      },
      ]);

  const retrieveCollectingStatus = async () => {
    setIsCollecting(await linkGrabberApi.isCollecting());
  };

  async function handleGetLinkGrabber() {
    const links = await linkGrabberApi.queryLinks()
    setLinkgrabberList(links)
  }

  async function movetoDownloadList(uuid: string) {
      console.log(`Move UUID ${uuid} to download list`)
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
              {/*<div>*/}
              {/*    <button type="button" onClick={handleGetLinkGrabber}>*/}
              {/*        Get*/}
              {/*    </button>*/}
              {/*</div>*/}
   
              <ul className="list border" style={{ flex: "none" }}>
                  {linkgrabberList.map((x, i) => (
                      <li key={x.uuid ?? i}>
                          <i>
                              {
                                  x.availability == 'ONLINE'?
                                      'signal_cellular_4_bar':
                                      x.availability == 'OFFLINE' ?
                                          'signal_cellular_off' :
                                          x.availability == 'UNKNOWN' ?
                                              'signal_cellular_connected_no_internet_4_bar' :
                                              'signal_cellular_connected_no_internet_0_bar'
                              }</i>
                          <div className="max" style={{ minWidth: 0 }}>
                              <h6 className="small truncate">{x.name}</h6>
                              <div>{x.bytesTotal} bytes</div>
                          </div>
                          <button type="button" className="circle transparent">
                              <i>send</i>
                          </button>
                      </li>
                  ))}
              </ul>
          </div>
      </div>
  );
}
