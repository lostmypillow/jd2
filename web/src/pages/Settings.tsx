import { useState } from "react";
// import { updateApi, jdApi, deviceApi } from "../api";

export function Settings() {
  const [updateAvailable, setUpdateAvailable] = useState(false);
  const [combinedVersion, setCombinedVersion] = useState("N/A");
  const [uptime, setUptime] = useState("");
  // async function getUpdateStatus() {
  //   setUpdateAvailable(await updateApi.isUpdateAvailable());
  // }
  // async function checkForUpdate() {
  //   await updateApi.runUpdateCheck();
  //   await getUpdateStatus();
  // }
  // async function restartAndUpdate() {
  //   await updateApi.restartAndUpdate();
  // }

  // async function getVersionAndRevision() {
  //   setCombinedVersion(
  //     (await jdApi.version()).toString() +
  //       " Revision " +
  //       (await jdApi.revision()).toString(),
  //   );
  // }

  // async function getUptime() {
  //   const ms = await jdApi.uptime();
  //   const totalSeconds = Math.floor(ms / 1000);
  //   const days = Math.floor(totalSeconds / 86400);
  //   const hours = Math.floor((totalSeconds % 86400) / 3600);
  //   const minutes = Math.floor((totalSeconds % 3600) / 60);
  //   const seconds = totalSeconds % 60;

  //   setUptime(`${days}d ${hours}h ${minutes}m ${seconds}s`);
  // }

  // async function pingDevice() {
  //   console.log(await deviceApi.ping());
  // }
  return (
    <ul className="list">
      <li>
        <div className="max">Version: {combinedVersion}</div>
        <button
          type="button"
          className="circle transparent"
          // onClick={getVersionAndRevision}
          aria-label="refresh"
        >
          <i>refresh</i>
        </button>
      </li>
      <li>
        <div className="max">
          Uptime:
          <span style={{ fontFamily: "monospace" }}>
            {"\u00A0"}
            {uptime}
          </span>
        </div>
        <button
          type="button"
          className="circle transparent"
          // onClick={getUptime}
          aria-label="refresh"
        >
          <i>refresh</i>
        </button>
      </li>
      <li>
        <div className="max">
          Updates: {updateAvailable ? "Update is available" : "None (up to date)"}
        </div>
        <button
          type="button"
          className="circle transparent"
          // onClick={checkForUpdate}
          aria-label="refresh"
        >
          <i>refresh</i>
        </button>
      </li>
      {/* <button onClick={getUpdateStatus}>trigger update (temporary)</button> */}
      <li>
        <button
          type="button"
          // onClick={restartAndUpdate}
          disabled={!updateAvailable}
        >
          Restart and Update
        </button>
      </li>

      <li>
        <button type="button" 
        // onClick={pingDevice}
        >
          Ping
        </button>
      </li>
    </ul>
  );
}
