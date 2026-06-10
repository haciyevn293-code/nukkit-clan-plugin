# Nukkit Clan Plugin (English)

Professional Clan System for Nukkit servers.

## Features

### 🎯 Main Features
- **Create Clan** - Players can create their own clans
- **Join Clan** - Request system to join clans
- **Clan Chat** - Private clan messages (`/cc` command)
- **Management System** - Leaders can manage members and clan settings

### 👥 Member Management
- Add/Remove members
- Rank system (Leader, Member)
- Accept/Deny join requests
- Member listing

### 💬 Clan Chat
Format: `[PREFIX] RANK NICK: MESSAGE`

Example:
```
[AXL] Leader Player1: Hello clan!
[AXL] Member Player2: Hi!
```

## Commands

### Main Command
`/clan` or `/c`

Opens the clan menu with all options!

### Chat Command
`/cc <message>` - Send clan chat message

## UI Menu Options

### For Players Without a Clan
- **Create Clan** - Create a new clan
- **Join Clan** - Request to join a clan

### For Clan Members
- **Clan Info** - View clan information
- **My Clan** - View your clan details
- **Members** - List all clan members
- **Clan Chat** - Information about clan chat

### For Clan Leaders (Additional)
- **Join Requests** - Accept/Deny join requests
- **Settings** - Manage clan settings
  - Remove Member
  - Set Member Rank

## File Structure

```
plugins/
└── ClanPlugin/
    └── clans.txt
```

`clans.txt` Format:
```
ClanName|Prefix|LeaderName|Player1:Rank,Player2:Rank,...
```

## Permissions

```yaml
clan.command - Use clan commands
clan.create - Create a clan
clan.admin - Clan admin commands
```

## Requirements

- Nukkit Server
- Java 8+
- Maven (for building)

## Build

```bash
mvn clean package
```

JAR file will be created in `target/` directory.

## Installation

1. Copy JAR file to `plugins/` directory
2. Restart the server
3. Plugin will load automatically

## Planned Features

- [ ] Clan wars system
- [ ] Clan territories
- [ ] Clan levels and rewards
- [ ] Database support (MySQL/SQLite)
- [ ] Clan logos and colors
- [ ] Clan treasury system
- [ ] Discord integration

## Support

For issues or suggestions, use GitHub issues.

## License

MIT License

---

**Developer**: haciyevn293  
**Version**: 1.0.0  
**Last Updated**: 2026