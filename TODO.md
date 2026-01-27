# Todo

There are some different data sources in the `sources` folder. We'd recommend
working in the following order:

## 0. Check that Redis works

Make sure you have run `redis-stack-server` in a terminal first or with Docker. This ensures that Redis is running.

- [ ] Try storing and reading a simple key-value pair in Redis and see if it
      works.

- [ ] Try storing and reading a JSON object in Redis and see if it works.

## 1. User session data

There is a `loaders.SessionLoader` class with a half implemented `load` method. Your job is to finish implementing it. 

It should read the CSV file in `sources` called `sessions`, convert it to JSON, and store it in Redis.

- [ ] All CSV rows are processed (header skipped).
- [ ] Each row becomes a session object with mapped fields.
- [ ] A JSON document for each session is written to Redis under `session:<id>`.
- [ ] Spot-check using `redis.get("session:<knownId>")` to ensure it returns the expected JSON.

## 2. Notification data

There is a table in the `bleeter.sqlite` database called `notifications`, update the `loaders.NotificationLoader.load()` method to do the following:

- [ ] Extract the data from the table, there is a `db.SqliteDB` class to help connect.

- [ ] Transform each row as needed to prepare it for storage in Redis JSON.

- [ ] Store the JSON representation in Redis

**Optional extension**

- [ ] There are two different types of notification: comments and likes. Make an index
for each type of notification to speed up searching and querying.

## 3. Hashtags

There is a `bleets_archive.txt` file in the `sources` folder, pdate the `loaders.HashtagLoader.load()` method to do the following:

- [ ] Read the file using your preferred programming language

- [ ] Count the occurrences of each hashtag

- [ ] Store the count for each hashtag as a key value pair in Redis, e.g.
      `hashtag:winning : 73`

**Optional extension**

There is also a table of `bleets` in the `bleeter.sqlite` database which
contains hashtags! Include the hashtag counts from the database table as well as
the text file.

Great work! You've learned how to work with Redis as a key/value store and as a
document store.
