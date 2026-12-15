<template>

  <!-- Hero -->
  <section
      id="hero"
      class="hero section"
  >

    <div class="container">
      <div class="row g-0 align-items-center">

        <div
            class="col-lg-6 hero-content"
            data-aos="fade-right"
        >
          <div class="content-wrapper">
            <h1 class="hero-title">
              <span class="hero-title-name">Jiwon Eom</span>
              <span class="hero-title-sep"></span>
              <br>
              <span class="hero-title-sub">Software Developer</span>
            </h1>
            <p class="lead">
              웹·모바일 서비스부터 실시간 게임 시스템까지, 아이디어를 동작하는 소프트웨어로 설계하고 구현합니다.
              클라이언트와 백엔드·DB를 아우르며 문제를 끝까지 해결하는 개발을 지향합니다.
            </p>

            <div
                class="hero-actions"
                data-aos="fade-up"
                data-aos-delay="200"
            >
              <a
                  href="#portfolio"
                  class="btn btn-primary"
                  @click.prevent="scrollToPortfolio"
              >
                프로젝트 보기
              </a>
              <a
                  href="#contact"
                  class="btn btn-outline"
                  @click.prevent="scrollToContact"
              >
                연락하기
              </a>
            </div>

            <div
                class="social-links"
                data-aos="fade-up"
                data-aos-delay="300"
            >
              <a
                  href="https://github.com/wonjiee"
                  target="_blank"
                  rel="noopener"
              >
                <i class="bi bi-github"></i>
              </a>
            </div>
          </div>
        </div>

        <div
            class="col-lg-6 hero-image"
            data-aos="fade-left"
        >
          <div class="image-container">
            <div class="floating-elements">
              <div class="floating-card card-1">
                <i class="bi bi-server"></i>
                <span>Backend &amp; Web</span>
              </div>
              <div class="floating-card card-2">
                <i class="bi bi-layers"></i>
                <span>App &amp; Game Client</span>
              </div>
              <div class="floating-card card-3">
                <i class="bi bi-cpu"></i>
                <span>Problem Solving</span>
              </div>
            </div>
            <img
                src="/style/img/profile/profile.webp"
                alt="Jiwon Eom"
                class="img-fluid hero-main-image"
            >
            <div class="image-overlay"></div>
          </div>
        </div>

      </div>
    </div>

  </section>

  <!-- About -->
  <section
      id="about"
      class="about section"
  >

    <div class="container section-title">
      <h2>About</h2>
      <p>소개</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <div class="row align-items-center">

        <div
            class="col-lg-5"
            data-aos="fade-right"
        >
          <div class="profile-image-wrapper">
            <div class="profile-image">
              <img
                  src="/style/img/profile/profile.webp"
                  alt="Profile"
                  class="img-fluid"
              >
            </div>
          </div>
        </div>

        <div
            class="col-lg-7"
            data-aos="fade-left"
        >
          <div class="about-content">
            <div class="intro">
              <h2>안녕하세요, 소프트웨어 개발자 엄지원입니다</h2>
              <p>
                머릿속 아이디어를 실제 사용자가 경험할 수 있는 서비스와 시스템으로 구현하고, 피드백과 데이터를 바탕으로 개선하는 과정을 좋아합니다.
              </p>
              <p>
                Spring Boot 기반 백엔드와 Vue·Android 클라이언트 개발부터, 알고리즘을 활용한 절차적 맵 생성 및 자동화 도구 제작까지 플랫폼에 구애받지 않고 필요한 기술을 익혀 프로젝트에 적용해 왔습니다.
              </p>
              <p>
                설계부터 배포·운영까지의 전체 흐름을 이해하며, 복잡한 문제를 구조적으로 풀어내는 개발자를 지향합니다.
              </p>
            </div>

            <div class="journey-timeline">
              <div
                  v-for="item in journeyTimeline"
                  :key="`${item.year}-${item.title}`"
                  class="timeline-item"
              >
                <div class="year">{{ item.year }}</div>
                <div class="description">
                  <strong>{{ item.title }}</strong>
                  <div class="small text-muted mt-1">{{ item.detail }}</div>
                </div>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>

  </section>

  <!-- Skills -->
  <section
      id="skills"
      class="skills section light-background"
  >

    <div class="container section-title">
      <h2>Skills</h2>
      <p>사용 기술</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <p class="text-center text-muted mb-4 skills-intro">
        프로젝트를 진행하며 직접 적용해 보고, 지속적으로 학습 중인 기술들입니다.
      </p>

      <div class="row g-4 justify-content-center">

        <div
            v-for="category in skillCategories"
            :key="category.title"
            class="col-md-6 col-lg-3"
            data-aos="fade-up"
        >
          <div class="skill-category-card h-100">
            <div class="skill-category-icon">
              <i :class="category.icon"></i>
            </div>
            <h3>{{ category.title }}</h3>
            <p class="skill-category-desc">
              {{ category.description }}
            </p>
            <ul class="skill-tag-list">
              <li
                  v-for="tag in category.tags"
                  :key="tag"
              >
                {{ tag }}
              </li>
            </ul>
          </div>
        </div>

      </div>

    </div>

  </section>

  <!-- Certifications & Awards -->
  <section
      id="credentials"
      class="resume section"
  >

    <div class="container section-title">
      <h2>Credentials</h2>
      <p>자격증 · 수상</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <div class="row g-5">

        <div
            v-for="group in credentialGroups"
            :key="group.title"
            class="col-lg-6 education-section credential-group"
            data-aos="fade-up"
        >
          <div class="section-header">
            <h2>
              <i :class="group.icon"></i>
              {{ group.title }}
            </h2>
          </div>

          <div class="education-timeline">
            <div class="timeline-track"></div>

            <div
                v-for="item in group.items"
                :key="item.title"
                class="education-item"
            >
              <div class="timeline-marker"></div>
              <div class="education-content">
                <div class="degree-header">
                  <h3>{{ item.title }}</h3>
                  <span class="year">{{ item.date }}</span>
                </div>
                <div class="institution">{{ item.issuer }}</div>
                <p v-if="item.detail">{{ item.detail }}</p>
              </div>
            </div>
          </div>
        </div>

      </div>

    </div>

  </section>

  <!-- Featured Projects -->
  <section
      id="portfolio"
      class="portfolio section"
  >

    <div class="container section-title">
      <h2>Portfolio</h2>
      <p>주요 프로젝트</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <p
          v-if="featuredLoading"
          class="text-center text-muted py-4"
      >
        불러오는 중…
      </p>

      <div
          v-else
          class="row g-4"
      >
        <div
            v-for="(project, index) in featuredProjects"
            :key="project.id"
            class="col-xl-4 col-md-6"
            data-aos="fade-up"
            :data-aos-delay="100 + index * 80"
        >
          <PortfolioCard
              :project="project"
              featured
              :revealed="isRevealed(project.id)"
              @click="onCardClick(project.id, $event)"
          />
        </div>
      </div>

      <p
          v-if="!featuredLoading && featuredProjects.length === 0"
          class="text-center text-muted mb-4"
          data-aos="fade-up"
      >
        추천으로 설정된 프로젝트가 없습니다.
      </p>

      <div
          v-if="!featuredLoading"
          class="text-center mt-4"
          data-aos="fade-up"
          data-aos-delay="150"
      >
        <router-link
            to="/projects"
            class="btn btn-primary"
        >
          전체 프로젝트 보기
        </router-link>
      </div>

    </div>

  </section>

  <!-- Blog preview -->
  <section
      id="blog"
      class="section light-background"
  >

    <div class="container section-title">
      <h2>Blog</h2>
      <p>최근 게시물</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <p
          v-if="postsLoading"
          class="text-muted py-4"
      >
        불러오는 중…
      </p>

      <div v-else>
        <div
            v-for="(post, index) in previewPosts"
            :key="post.id"
            class="mb-3"
            data-aos="fade-up"
            :data-aos-delay="100 + index * 80"
        >
          <router-link
              :to="`/posts/${post.id}`"
              class="text-decoration-none"
          >
            <h5>
              <span
                  v-if="post.pinned"
                  class="badge bg-primary me-1"
              >고정</span>
              {{ post.title }}
            </h5>
          </router-link>
          <p class="text-muted small mb-0">
            {{ formatDate(post.createdAt) }}
          </p>
        </div>
      </div>

      <router-link
          v-if="!postsLoading"
          to="/posts"
          class="btn btn-outline-primary mt-2"
          data-aos="fade-up"
          data-aos-delay="150"
      >
        전체 글 보기
      </router-link>

    </div>

  </section>

  <!-- Contact -->
  <section
      id="contact"
      class="contact section light-background"
  >

    <div class="container section-title">
      <h2>Contact</h2>
      <p>연락처</p>
    </div>

    <div
        class="container"
        data-aos="fade-up"
    >

      <div class="row g-4 g-lg-5">

        <div class="col-lg-5">
          <div class="info-box">
            <h3>연락처</h3>
            <p class="mb-4">
              프로젝트나 채용 관련 문의는 언제든 편하게 연락해 주세요.
            </p>

            <div class="info-item">
              <div class="icon-box">
                <i class="bi bi-github"></i>
              </div>
              <div class="content">
                <h4>GitHub</h4>
                <p>
                  <a
                      href="https://github.com/wonjiee"
                      target="_blank"
                      rel="noopener"
                  >
                    github.com/wonjiee
                  </a>
                </p>
              </div>
            </div>

            <div class="info-item">
              <div class="icon-box">
                <i class="bi bi-envelope"></i>
              </div>
              <div class="content">
                <h4>Email</h4>
                <p>
                  <a href="mailto:wonjiee01@gmail.com">
                    wonjiee01@gmail.com
                  </a>
                </p>
              </div>
            </div>

          </div>
        </div>

        <div class="col-lg-7">
          <div class="contact-form">
            <h3>문의하기</h3>
            <p>이메일과 메시지를 남겨 주세요.</p>

            <form @submit.prevent="submitContact">
              <div class="row gy-3">
                <div class="col-md-6">
                  <input
                      v-model="contactForm.name"
                      type="text"
                      class="form-control"
                      placeholder="이름 (선택)"
                  >
                </div>
                <div class="col-md-6">
                  <input
                      v-model="contactForm.email"
                      type="email"
                      class="form-control"
                      placeholder="이메일 *"
                      required
                  >
                </div>
                <div class="col-12">
                  <textarea
                      v-model="contactForm.message"
                      class="form-control"
                      rows="6"
                      placeholder="메시지 *"
                      required
                  ></textarea>
                </div>
                <div class="col-12">
                  <p
                      v-if="contactSuccess"
                      class="text-success small mb-2"
                  >
                    {{ contactSuccess }}
                  </p>
                  <p
                      v-if="contactError"
                      class="text-danger small mb-2"
                  >
                    {{ contactError }}
                  </p>
                  <button
                      type="submit"
                      class="btn btn-primary"
                      :disabled="contactSending"
                  >
                    {{ contactSending ? '전송 중…' : '메시지 보내기' }}
                  </button>
                </div>
              </div>
            </form>
          </div>
        </div>

      </div>

    </div>

  </section>

</template>

<script setup>

import { ref, computed, onMounted, nextTick } from 'vue'
import { useRoute } from 'vue-router'
import api from '@/api/axios'
import { usePortfolioCardReveal } from '@/composables/usePortfolioCardReveal'
import { refreshAos } from '@/composables/useTemplateEffects'
import { isHomeSectionHash, scrollToHomeSection } from '@/utils/scroll'
import PortfolioCard from '@/components/PortfolioCard.vue'

const route = useRoute()
const { isRevealed, onCardClick } = usePortfolioCardReveal()

const featuredProjects = ref([])
const posts = ref([])
const featuredLoading = ref(true)
const postsLoading = ref(true)

const previewPosts = computed(() => posts.value.slice(0, 3))

const contactForm = ref({
  name: '',
  email: '',
  message: ''
})

const contactSending = ref(false)
const contactSuccess = ref('')
const contactError = ref('')

const journeyTimeline = [
  {
    year: '2024.09 - 2026.12',
    title: '국립부경대학교 프로그래밍 동아리 WAP',
    detail: '팀 프로젝트 개발 및 알고리즘 스터디 참여'
  },
  {
    year: '2021.03 - 2027.02',
    title: '국립부경대학교 컴퓨터공학 전공',
    detail: '학사 과정 졸업 예정 · 학점 4.21 / 4.5'
  }
]

const skillCategories = [
  {
    title: 'Backend',
    icon: 'bi bi-server',
    description: 'REST API 서버 구축, 인증 및 데이터 처리',
    tags: ['Java', 'Spring Boot', 'Spring Security', 'JPA', 'JWT', 'MySQL', 'TiDB']
  },
  {
    title: 'Web Frontend',
    icon: 'bi bi-window',
    description: '반응형 웹 화면 구성 및 상태·데이터 연동',
    tags: ['Vue 3', 'JavaScript', 'Vite', 'Pinia', 'Bootstrap']
  },
  {
    title: 'App & Game',
    icon: 'bi bi-layers',
    description: '모바일 앱 및 실시간 클라이언트 시스템 구현',
    tags: ['Android', 'Retrofit', 'Unity', 'C#', 'URP', 'Addressables']
  },
  {
    title: 'Tools & Infra',
    icon: 'bi bi-tools',
    description: '버전 관리, 컨테이너 빌드 및 클라우드 배포',
    tags: ['Git', 'GitHub', 'Docker', 'Gradle', 'Vercel', 'Render']
  }
]

const credentialGroups = [
  {
    title: '자격증',
    icon: 'bi bi-patch-check',
    items: [
      { title: '빅데이터분석기사', issuer: '한국데이터산업진흥원', date: '2026.12', detail: '최종합격' },
      { title: 'SQL개발자 (SQLD)', issuer: '한국데이터산업진흥원', date: '2026.12', detail: '최종합격' },
      { title: '데이터분석준전문가 (ADsP)', issuer: '한국데이터산업진흥원', date: '2026.11', detail: '최종합격' },
      { title: '정보처리기사', issuer: '한국산업인력공단', date: '2026.09', detail: '최종합격' },
      { title: 'TOEIC Speaking', issuer: 'ETS', date: '2026.09', detail: '140점 · Intermediate High' }
    ]
  },
  {
    title: '수상',
    icon: 'bi bi-trophy',
    items: [
      { title: '2026 컴퓨터·인공지능공학부 DevDay 캡스톤디자인 경진대회 장려상', issuer: '국립부경대학교 소프트웨어융합혁신원', date: '2026.12', detail: '4인 멀티플레이 협동 게임 「사노비」' },
      { title: '2026 소프트웨어융합혁신원 프로그래밍 경진대회 장려상', issuer: '국립부경대학교 소프트웨어융합혁신원', date: '2026.05' },
      { title: '2025학년도 1학기 프로그래밍 경진대회 장려상', issuer: '국립부경대학교 소프트웨어융합혁신원', date: '2025.05' }
    ]
  }
]

function formatDate(date) {

  if (!date) return ''

  return new Date(date).toLocaleDateString('ko-KR')
}

function scrollToContact() {

  scrollToHomeSection('#contact')
}

function scrollToPortfolio() {

  scrollToHomeSection('#portfolio')
}

async function loadFeaturedProjects() {

  featuredLoading.value = true

  try {

    const res = await api.get('/api/projects/featured')
    featuredProjects.value = res.data

  } catch (error) {

    console.error(error)

  } finally {

    featuredLoading.value = false
  }
}

async function loadPosts() {

  postsLoading.value = true

  try {

    const res = await api.get('/api/posts')
    posts.value = res.data

  } catch (error) {

    console.error(error)

  } finally {

    postsLoading.value = false
  }
}

async function submitContact() {

  contactSuccess.value = ''
  contactError.value = ''
  contactSending.value = true

  try {

    await api.post('/api/contacts', {
      name: contactForm.value.name,
      email: contactForm.value.email,
      message: contactForm.value.message
    })

    contactSuccess.value = '메시지가 전달되었습니다. 감사합니다!'
    contactForm.value = {
      name: '',
      email: '',
      message: ''
    }

  } catch (error) {

    const data = error.response?.data

    contactError.value =
        data?.message
        || data?.detail
        || '전송에 실패했습니다. 잠시 후 다시 시도해 주세요.'

  } finally {

    contactSending.value = false
  }
}

onMounted(async () => {

  await Promise.all([loadFeaturedProjects(), loadPosts()])
  await nextTick()
  refreshAos()

  // 뒤로/앞으로 가기로 돌아온 경우: 주소의 #해시 대신 떠날 때의 스크롤 위치를 복원
  const savedScroll = window.history.state?.scroll

  if (savedScroll) {

    window.scrollTo({ left: savedScroll.left, top: savedScroll.top })
    return
  }

  if (isHomeSectionHash(route.hash)) {

    await scrollToHomeSection(route.hash)
  }
})

</script>

<style scoped>
.hero-title-name {
  display: inline-block;
}

.hero-title-sep {
  display: inline-block;
  margin-left: 0.4rem;
  font-weight: 600;
  color: color-mix(in srgb, var(--heading-color), transparent 35%);
}

.hero-title-sub {
  display: inline-block;
  margin-top: 0.35rem;
  font-size: 0.72em;
  font-weight: 600;
  line-height: 1.25;
  color: color-mix(in srgb, var(--default-color), transparent 10%);
}

.skills-intro {
  max-width: 36rem;
  margin-left: auto;
  margin-right: auto;
}

.skill-category-card {
  background: var(--surface-color);
  border: 1px solid color-mix(in srgb, var(--accent-color), transparent 85%);
  border-radius: 8px;
  padding: 1.5rem;
  text-align: center;
  transition: 0.3s;
}

.skill-category-card:hover {
  border-color: var(--accent-color);
  box-shadow: 0 8px 24px rgba(6, 92, 194, 0.1);
}

.skill-category-icon {
  width: 56px;
  height: 56px;
  margin: 0 auto 1rem;
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 50%;
  background: color-mix(in srgb, var(--accent-color), transparent 88%);
  color: var(--accent-color);
  font-size: 1.5rem;
}

.skill-category-card h3 {
  font-family: var(--heading-font);
  font-size: 1.1rem;
  color: var(--heading-color);
  margin-bottom: 0.5rem;
}

.skill-category-desc {
  font-size: 0.875rem;
  color: color-mix(in srgb, var(--default-color), transparent 25%);
  margin-bottom: 1rem;
}

.skill-tag-list {
  list-style: none;
  padding: 0;
  margin: 0;
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  justify-content: center;
}

.skill-tag-list li {
  font-size: 0.8rem;
  font-weight: 500;
  padding: 0.35rem 0.65rem;
  border-radius: 4px;
  background: color-mix(in srgb, var(--accent-color), transparent 90%);
  color: var(--heading-color);
}
</style>
