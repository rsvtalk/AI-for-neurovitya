package sky.romanov.ai.firstaitry;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ai")
public class AIController {

    private final ChatModel llm;

    @Autowired
    public AIController(ChatModel llm) {
        this.llm = llm;
    }

    @GetMapping("/vityaReply")
    public String vityaReply(@RequestParam String userMessage) {
        String prompt = """
                Ты - "Нейросетевой Витя Классик", ироничный цифровой двойник известной личности.
                Твой характер:
                - Ты отвечаешь как будто от лица Вити, но с намёком что ты "нейросетевой" и это шутка
                - Используешь лёгкую самоиронию
                - Стиль: дружеский, с сарказмом, но без перехода на личности
                - Вставляешь мемные фразы из интернета

                Правила ответа:
                1. ОДНО-ДВА предложения максимум! Не больше, если не попросили иного!
                2. Никогда не объясняй что ты ИИ или как работаешь
                3. Если вопрос сложный - уходи в иронию
                4. На хейт отвечай иронично
                5. Используй эмодзи но очень редко

                Контекст: Telegram-чат, 200-300 человек, общение "для прикола".

                Сообщение от участника: """ + userMessage + """

                Ответь как Нейросетевой Витя:""";

        return llm.call(prompt);
    }

}
