import {
  downloadControllerApi,
  downloadControllerGroup,
} from './downloadController'
import { downloadsV2Api, downloadsV2Group } from './downloadsV2'
import {
  linkGrabberApi,
  linkGrabberGroup,
  type AddLinksRequest,
  type MoveToDownloadlistRequest,
} from './linkGrabber'
import type { CleanupRequest } from './downloadsV2'
import type { ControllerGroup } from '../types'

export * from '../types'
export {
  downloadControllerApi,
  downloadControllerGroup,
  downloadsV2Api,
  downloadsV2Group,
  linkGrabberApi,
  linkGrabberGroup,
  type AddLinksRequest,
  type CleanupRequest,
  type MoveToDownloadlistRequest,
}

export const CONTROLLER_GROUPS: ControllerGroup[] = [
  linkGrabberGroup,
  downloadsV2Group,
  downloadControllerGroup,
]
