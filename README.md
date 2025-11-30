<h1 align="center">🎫 TicketPlus</h1>
<p align="center">
  <strong>Event Ticket Booking System using Java, Hibernate, and MySQL</strong>
</p>

<br>

<h2>📌 Overview</h2>
<p>
  TicketPlus is an event ticket booking system developed using <b>Java</b>, <b>Hibernate ORM</b>, and <b>MySQL</b>.  
  The application lets users browse events, view seat availability, and place bookings.  
</p>

<hr>

<h2>💡 Features</h2>
<ul>
  <li>Add, update, and delete events</li>
  <li>View event list and seat availability</li>
  <li>Book and cancel tickets</li>
  <li>Real-time seat tracking</li>
  <li>Hibernate ORM for DB operations</li>
  <li>MySQL backend</li>
</ul>

<hr>

<h2>🛠 Technologies Used</h2>
<ul>
  <li><b>Java</b></li>
  <li><b>Hibernate ORM</b></li>
  <li><b>MySQL Database</b></li>
  <li><b>Maven / Gradle</b></li>
  <li><b>IntelliJ IDEA</b></li>
  <li><b>Git & GitHub</b></li>
</ul>

<hr>

<h2>📂 Project Structure</h2>

<pre>
TicketPlus/
 ├── src/main/java/
 │     ├── dao/
 │     ├── entity/
 │     ├── service/
 │     ├── util/
 │     └── main/
 ├── src/main/resources/
 │     ├── hibernate.cfg.xml
 │     └── application.properties
 ├── pom.xml / build.gradle
 └── README.md
</pre>

<hr>

<h2>🗄 Database Setup</h2>

<h3>1. Create MySQL Database</h3>
<pre>
CREATE DATABASE ticketplus;
</pre>

<h3>2. Update Credentials in <code>hibernate.cfg.xml</code></h3>
<pre>
&lt;property name="hibernate.connection.username"&gt;root&lt;/property&gt;
&lt;property name="hibernate.connection.password"&gt;your_password&lt;/property&gt;
</pre>

<hr>

<h2>▶️ How to Run</h2>

<h3>Clone the Repo</h3>
<pre>
git clone https://github.com/your-username/TicketPlus.git
cd TicketPlus
</pre>

<h3>Build & Run (Maven)</h3>
<pre>
mvn clean install
mvn exec:java
</pre>

<hr>

<h2>⚙️ Hibernate Configuration</h2>
<pre>
&lt;hibernate-configuration&gt;
  &lt;session-factory&gt;
    &lt;property name="hibernate.dialect"&gt;org.hibernate.dialect.MySQL8Dialect&lt;/property&gt;
    &lt;property name="hibernate.connection.driver_class"&gt;com.mysql.cj.jdbc.Driver&lt;/property&gt;
    &lt;property name="hibernate.connection.url"&gt;jdbc:mysql://localhost:3306/ticketplus&lt;/property&gt;
    &lt;property name="hibernate.hbm2ddl.auto"&gt;update&lt;/property&gt;
    &lt;property name="show_sql"&gt;true&lt;/property&gt;

    &lt;mapping class="entity.Event"/&gt;
    &lt;mapping class="entity.Booking"/&gt;
  &lt;/session-factory&gt;
&lt;/hibernate-configuration&gt;
</pre>

<hr>

<h2>📍 Sample Output</h2>
<pre>
Event List:
1. Music Fest - Available Seats: 120
2. Tech Expo - Available Seats: 80

Booking Successful:
User: Sourashis
Event: Music Fest
Seats: 2
</pre>

<hr>

<h2>🚀 Future Enhancements</h2>
<ul>
  <li>User authentication system</li>
  <li>Admin dashboard</li>
  <li>Payment gateway simulation</li>
  <li>Notifications via email or SMS</li>
  <li>Web UI using Spring Boot + React</li>
</ul>

<hr>

<h2>👤 Developer</h2>
<p><b>Sourashis Dixit</b></p>
