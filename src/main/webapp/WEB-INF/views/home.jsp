<%@ taglib prefix="sec"
uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>SAKHI | Empower. Support. Rise.</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<!-- NAVBAR -->
<header class="navbar">

    <a href="${pageContext.request.contextPath}/home"
       class="logo">
        SAKHI<span>.</span>
        <small>Empowerment & Support</small>
    </a>

	<nav class="navbar">

	    <a href="/">Home</a>
	    <a href="#about">About</a>
	    <a href="#features">Features</a>

	    <!-- Only for logged-in users -->
	    <sec:authorize access="isAuthenticated()">

	        <a href="/user/notifications">
	            Notifications 🔔
	        </a>

	        <a href="/user/profile">
	            My Profile 👤
	        </a>

	        <form action="/logout" method="post"
	              style="display:inline;">

	            <input type="hidden"
	                   name="${_csrf.parameterName}"
	                   value="${_csrf.token}">

	            <button type="submit">
	                Logout
	            </button>

	        </form>

			
			<!-- Visible only when user is logged in -->
			<sec:authorize access="isAuthenticated()">

			    <a href="/user/notifications">Notifications 🔔</a>

			    <a href="/user/profile">Profile 👤</a>

			    <form action="/logout" method="post" style="display:inline;">

			        <input type="hidden"
			               name="${_csrf.parameterName}"
			               value="${_csrf.token}">

			        <button type="submit">Logout</button>

			    </form>

			</sec:authorize>

			<!-- Visible only when user is not logged in -->
			<sec:authorize access="isAnonymous()">

			    <a href="/login">Login</a>

			    <a href="/register">Register</a>

			</sec:authorize>

	</nav>


    <div class="nav-actions">
        <a href="${pageContext.request.contextPath}/login"
           class="login-btn">Login</a>

        <a href="${pageContext.request.contextPath}/register"
           class="register-btn">Join SAKHI ↗</a>
    </div>

</header>


<!-- HERO SECTION -->
<section class="hero" id="home">

    <div class="hero-content">

        <div class="hero-tag">
            ✦ A COMMUNITY THAT STANDS TOGETHER
        </div>

        <h1>
            Your voice.<br>
            Your rights.<br>
            <span>Your strength.</span>
        </h1>

        <p>
            Every woman deserves to feel safe, heard and empowered.
            SAKHI brings awareness, support and resources together
            to help you take your next step with confidence.
        </p>

        <div class="hero-buttons">

            <a href="${pageContext.request.contextPath}/register"
               class="primary-btn">
                Become a Member ↗
            </a>

            <a href="#about" class="secondary-btn">
                Discover SAKHI →
            </a>

        </div>

        <div class="hero-note">
            <span class="note-icon">✿</span>
            A space for awareness, dignity and support.
        </div>

    </div>

    <div class="hero-visual">

        <div class="hero-image">
            <div class="image-overlay">
                <span>STRONGER TOGETHER</span>
                <h2>Every voice<br>matters.</h2>
            </div>
        </div>

        <div class="floating-card floating-top">
            <span>✦</span>
            Know your rights
        </div>

        <div class="floating-card floating-bottom">
            <span>♡</span>
            You are not alone.
        </div>

        <div class="circle-decoration"></div>

    </div>

</section>


<!-- MESSAGE STRIP -->
<section class="message-strip">
    <span>EMPOWERMENT</span>
    <span>✦</span>
    <span>AWARENESS</span>
    <span>✦</span>
    <span>SUPPORT</span>
    <span>✦</span>
    <span>EQUALITY</span>
    <span>✦</span>
    <span>EMPOWERMENT</span>
</section>


<!-- ABOUT SECTION -->
<section class="about-section" id="about">

    <div class="section-label">01 — WHO WE ARE</div>

    <div class="about-content">

        <h2>
            A little support<br>
            can create <span>a big change.</span>
        </h2>

        <div class="about-description">
            <p>
                SAKHI is a digital platform designed to connect women
                with knowledge, support resources and a community
                that believes every voice deserves to be heard.
            </p>

            <p>
                Whether you want to understand your rights, explore
                support organizations or learn how to seek assistance,
                SAKHI is a place to begin.
            </p>

            <a href="${pageContext.request.contextPath}/register"
               class="text-link">
                Be part of the movement ↗
            </a>
        </div>

    </div>

</section>


<!-- FEATURES SECTION -->
<section class="features-section" id="rights">

    <div class="section-heading">

        <div>
            <div class="section-label">02 — EXPLORE SAKHI</div>
            <h2>Knowledge is your <span>power.</span></h2>
        </div>

        <p>
            Explore resources and services designed to
            help you make informed decisions.
        </p>

    </div>

    <div class="feature-grid">

        <article class="feature-card card-purple">
            <div class="feature-icon">⚖</div>
            <span class="feature-number">01</span>
            <h3>Know Your Rights</h3>
            <p>
                Understand women's legal rights, protections
                and important laws in India.
            </p>
            <a href="#rights">Explore awareness →</a>
        </article>

        <article class="feature-card card-pink">
            <div class="feature-icon">♡</div>
            <span class="feature-number">02</span>
            <h3>Raise Your Voice</h3>
            <p>
                Learn how to submit a complaint and
                understand the complaint process.
            </p>
            <a href="${pageContext.request.contextPath}/register">
                Get started →
            </a>
        </article>

        <article class="feature-card card-peach">
            <div class="feature-icon">⌕</div>
            <span class="feature-number">03</span>
            <h3>Find Support</h3>
            <p>
                Discover NGOs and support organizations
                that can help you.
            </p>
            <a href="#support">Explore support →</a>
        </article>

        <article class="feature-card card-lavender">
            <div class="feature-icon">◷</div>
            <span class="feature-number">04</span>
            <h3>Track Complaints</h3>
            <p>
                Follow complaint updates and view
                your complaint status history.
            </p>
            <a href="${pageContext.request.contextPath}/login">
                Login to track →
            </a>
        </article>

    </div>

</section>


<!-- QUOTE SECTION -->
<section class="quote-section">

    <div class="quote-mark">“</div>

    <h2>
        When women support women,<br>
        <span>incredible things happen.</span>
    </h2>

    <p>Awareness creates confidence. Support creates strength.</p>

    <div class="quote-line"></div>

    <span class="quote-caption">THE SAKHI PROMISE</span>

</section>


<!-- SUPPORT SECTION -->
<section class="support-section" id="support">

    <div class="support-content">

        <div class="section-label">03 — YOU ARE NOT ALONE</div>

        <h2>
            Sometimes, the first step<br>
            is simply <span>asking for support.</span>
        </h2>

        <p>
            Explore available support organizations,
            understand your options and find information
            that can help you move forward.
        </p>

        <a href="${pageContext.request.contextPath}/register"
           class="primary-btn">
            Find Your Starting Point ↗
        </a>

        <small>
            SAKHI is an informational and support platform,
            not an emergency response service.
        </small>

    </div>

    <div class="support-decoration">
        <div class="support-circle">
            <span>SAKHI</span>
            <h3>Stronger<br>together.</h3>
            <span class="heart">♡</span>
        </div>
    </div>

</section>


<!-- CTA SECTION -->
<section class="cta-section">

    <div class="cta-content">
        <span>YOUR JOURNEY STARTS HERE</span>

        <h2>
            Your story matters.<br>
            Your future matters.
        </h2>

        <p>
            Join a platform built around awareness,
            dignity and empowerment.
        </p>

        <a href="${pageContext.request.contextPath}/register"
           class="cta-btn">
            Join the SAKHI Community ↗
        </a>
    </div>

</section>


<!-- FOOTER -->
<footer class="footer">

    <div class="footer-top">

        <div class="footer-brand">
            <h2>SAKHI<span>.</span></h2>
            <p>Empower. Support. Rise.</p>
            <small>
                Building awareness, encouraging support
                and celebrating every woman's strength.
            </small>
        </div>

        <div class="footer-column">
            <h4>Explore</h4>
            <a href="#home">Home</a>
            <a href="#about">About Us</a>
            <a href="#rights">Women's Rights</a>
        </div>

        <div class="footer-column">
            <h4>Account</h4>
            <a href="${pageContext.request.contextPath}/login">Login</a>
            <a href="${pageContext.request.contextPath}/register">Register</a>
        </div>

        <div class="footer-column">
            <h4>Support</h4>
            <a href="#support">Find Support</a>
            <a href="#rights">Awareness</a>
        </div>

    </div>

    <div class="footer-bottom">
        <span>© 2026 SAKHI. All rights reserved.</span>
        <span>Made with ♡ for empowerment.</span>
		
		<span>
		    Designed & Developed by
		    <strong class="developer-name">Shruti Lakhe</strong>
		    ♡
		</span>
    </div>

</footer>

</body>
</html>
