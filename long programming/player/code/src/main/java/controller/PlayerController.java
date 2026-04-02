import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {

    @Autowired
    PlayerRepository repo;

    @PostMapping
    public Player add(@RequestBody Player p) {
        return repo.save(p);
    }

    @GetMapping
    public List<Player> getAll() {
        return repo.findAll();
    }


    @GetMapping("/{id}")
    public Player getOne(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }


    @PutMapping("/{id}")
    public Player update(@PathVariable Long id, @RequestBody Player p) {
        Player old = repo.findById(id).orElse(null);
        if (old != null) {
            old.setPlayerName(p.getPlayerName());
            old.setPlayerTeamName(p.getPlayerTeamName());
            old.setPlayerGameName(p.getPlayerGameName());
            return repo.save(old);
        }
        return null;
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "Deleted";
    }
}