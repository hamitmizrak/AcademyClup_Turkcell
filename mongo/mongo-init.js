const dbName  = process.env.MONGO_DB_NAME || 'turkcell';
const appUser = process.env.MONGO_APP_USER || 'hamit';
const appPass = process.env.MONGO_APP_PASS || '123';

const appdb = db.getSiblingDB(dbName);
appdb.createUser({
    user: appUser,
    pwd: appPass,
    roles: [ { role: 'readWrite', db: dbName } ]
});
print(`[mongo-init] Created user ${appUser} on DB ${dbName}`);
