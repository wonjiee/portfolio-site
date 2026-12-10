export function parseTechStack(techStack) {

  if (!techStack) {
    return []
  }

  return String(techStack)
      .split(',')
      .map((tag) => tag.trim())
      .filter(Boolean)
}

export function previewTechTags(techStack, limit = 4) {

  const tags = parseTechStack(techStack)
  const visible = tags.slice(0, limit)
  const extra = Math.max(tags.length - limit, 0)

  return { visible, extra }
}

export function projectImageUrl(project) {

  return project?.imageUrl || '/style/img/abstract-bg-1.webp'
}

/** 유튜브 주소면 임베드용 주소를, 아니면 null을 반환 */
export function toYoutubeEmbedUrl(url) {

  if (!url) {
    return null
  }

  let parsed

  try {
    parsed = new URL(url)
  } catch {
    return null
  }

  const host = parsed.hostname.replace(/^(www\.|m\.)/, '')
  let id = null

  if (host === 'youtu.be') {
    id = parsed.pathname.slice(1).split('/')[0]
  } else if (host === 'youtube.com') {
    id = parsed.searchParams.get('v')
        || parsed.pathname.match(/^\/(?:embed|shorts|live)\/([^/?]+)/)?.[1]
  }

  if (!id || !/^[\w-]{6,}$/.test(id)) {
    return null
  }

  return `https://www.youtube-nocookie.com/embed/${id}`
}
