import { request } from '../lib/request'
import type { ControllerGroup, DownloadLink } from '../types'

export interface CleanupRequest {
  linkIds?: number[]
  packageIds?: number[]
  deleteFiles: boolean
}

export const downloadsV2Api = {
  queryLinks: () =>
    request<DownloadLink[]>('GET', '/v1/downloadsV2/queryLinks'),
  cleanup: (body: CleanupRequest) =>
    request<void>('POST', '/v1/downloadsV2/cleanup', { json: body }),
}

export const downloadsV2Group: ControllerGroup = {
  name: 'DownloadsV2Controller',
  basePath: '/v1/downloadsV2',
  endpoints: Object.keys(downloadsV2Api),
}
