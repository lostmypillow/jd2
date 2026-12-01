import { request } from '../lib/request'
import type {
  ControllerGroup,
  CrawledLink,
  LinkCollectingJob,
} from '../types'

export interface AddLinksRequest {
  links: string
  packageName?: string | null
  destinationFolder?: string | null
}

export interface MoveToDownloadlistRequest {
  linkIds?: number[]
  packageIds?: number[]
}

export const linkGrabberApi = {
  addLinks: (body: AddLinksRequest) =>
    request<LinkCollectingJob>('POST', '/v1/linkgrabberv2/addLinks', { json: body }),
  isCollecting: () =>
    request<boolean>('GET', '/v1/linkgrabberv2/isCollecting'),
  queryLinks: () =>
    request<CrawledLink[]>('GET', '/v1/linkgrabberv2/queryLinks'),
  moveToDownloadlist: (body: MoveToDownloadlistRequest) =>
    request<void>('POST', '/v1/linkgrabberv2/moveToDownloadlist', { json: body }),
  clearList: () =>
    request<boolean>('POST', '/v1/linkgrabberv2/clearList'),
}

export const linkGrabberGroup: ControllerGroup = {
  name: 'LinkGrabberController',
  basePath: '/v1/linkgrabberv2',
  endpoints: Object.keys(linkGrabberApi),
}
