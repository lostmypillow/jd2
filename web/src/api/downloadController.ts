import { request } from '../lib/request'
import type { ControllerGroup } from '../types'

export const downloadControllerApi = {
  getCurrentState: () =>
    request<string>('GET', '/v1/downloadcontroller/getCurrentState'),
  start: () =>
    request<boolean>('POST', '/v1/downloadcontroller/start'),
  stop: () =>
    request<boolean>('POST', '/v1/downloadcontroller/stop'),
}

export const downloadControllerGroup: ControllerGroup = {
  name: 'DownloadControllerController',
  basePath: '/v1/downloadcontroller',
  endpoints: Object.keys(downloadControllerApi),
}
