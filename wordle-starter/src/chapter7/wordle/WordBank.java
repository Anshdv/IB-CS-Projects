package chapter7.wordle;

import java.util.Random;

/**
 * The list of possible answers.
 *
 * This class is provided for you. You do not write it, you do not change it,
 * and you do not need to test it. Every word is exactly five letters long and
 * is written in capital letters.
 *
 * @author CS Department
 */
public class WordBank
{
    private static final String[] WORDS = {
        "ABBEY", "AGREE", "ALARM", "ALLOY", "AMBER", "ANGEL", "ANNOY", "APPLE",
        "ARGUE", "ARRAY", "ARROW", "ASSET", "BADGE", "BEACH", "BEGIN", "BELLY",
        "BERRY", "BLAME", "BLEND", "BLISS", "BLOOM", "BOARD", "BOOST", "BOOTH",
        "BRAVE", "BREAD", "BRICK", "BROOM", "BRUSH", "BUDDY", "BUGGY", "BUILD",
        "BUNNY", "CABIN", "CANDY", "CARRY", "CHAIR", "CHALK", "CHARM", "CHASE",
        "CHEEK", "CHEER", "CHILD", "CLAIM", "CLASS", "CLEAN", "CLIFF", "CLOCK",
        "CLOUD", "COAST", "COCOA", "COMMA", "COUNT", "CRANE", "CREEK", "CRISP",
        "CROSS", "CROWD", "CURRY", "CURVE", "DAISY", "DANCE", "DELAY", "DITTO",
        "DIZZY", "DODGE", "DRAFT", "DREAM", "DRESS", "DRIFT", "DRINK", "DRIVE",
        "EAGER", "EARLY", "EARTH", "EIGHT", "ELBOW", "EMPTY", "ENJOY", "EQUAL",
        "ERROR", "ESSAY", "EVENT", "EVERY", "EXACT", "FANCY", "FEAST", "FENCE",
        "FERRY", "FIELD", "FIGHT", "FINAL", "FIZZY", "FLAME", "FLASH", "FLEET",
        "FLOAT", "FLOOR", "FLOSS", "FLOUR", "FLUFF", "FOCUS", "FOGGY", "FORCE",
        "FRAME", "FRESH", "FROST", "FRUIT", "FUNNY", "FUZZY", "GEESE", "GHOST",
        "GIANT", "GLASS", "GLOBE", "GLOSS", "GOOSE", "GRACE", "GRAIN", "GRAPE",
        "GRASS", "GREAT", "GREED", "GREEN", "GREET", "GROOM", "GROUP", "GUARD",
        "GUESS", "GUIDE", "GUPPY", "HAPPY", "HEART", "HEAVY", "HELLO", "HILLY",
        "HIPPO", "HOBBY", "HOLLY", "HONEY", "HORSE", "HOTEL", "HOUSE", "HUMAN",
        "HURRY", "IMAGE", "INDEX", "INPUT", "ISSUE", "IVORY", "JAZZY", "JELLY",
        "JIFFY", "JOLLY", "JUDGE", "JUICE", "KITTY", "KNEEL", "KNIFE", "KNOCK",
        "LABEL", "LARGE", "LAUGH", "LAYER", "LEARN", "LEMON", "LEVEL", "LIGHT",
        "LIMIT", "LLAMA", "LOBBY", "LOCAL", "LODGE", "LOGIC", "LOOSE", "LOYAL",
        "LUCKY", "LUNCH", "MAGIC", "MAPLE", "MARCH", "MATCH", "MERRY", "METAL",
        "MODEL", "MONEY", "MONTH", "MOSSY", "MOTOR", "MOUSE", "MOVIE", "MUDDY",
        "MUSIC", "NERVE", "NEVER", "NIGHT", "NOBLE", "NOISE", "NORTH", "NOVEL",
        "NURSE", "OCCUR", "OCEAN", "ODDLY", "OFFER", "ONION", "OPERA", "ORBIT",
        "ORDER", "OTTER", "OWNER", "PAINT", "PANEL", "PAPER", "PARTY", "PATCH",
        "PEACE", "PEARL", "PENNY", "PETTY", "PHASE", "PHONE", "PIANO", "PIECE",
        "PILOT", "PIXEL", "PIZZA", "PLACE", "PLAIN", "PLANT", "PLATE", "POINT",
        "POPPY", "PORCH", "POUND", "POWER", "PRESS", "PRIDE", "PRINT", "PRIZE",
        "PROOF", "PROUD", "PUPPY", "PUTTY", "QUEEN", "QUERY", "QUEST", "QUICK",
        "QUIET", "QUILT", "QUOTE", "RADIO", "RAISE", "RALLY", "RANCH", "RANGE",
        "RAPID", "REACH", "REPLY", "RIDGE", "RIGHT", "RIVER", "ROBOT", "ROCKY",
        "ROOMY", "ROTOR", "ROUND", "ROYAL", "RURAL", "SALAD", "SANDY", "SASSY",
        "SAUCE", "SAVVY", "SCALE", "SCENE", "SCOOP", "SCORE", "SCOUT", "SEEDY",
        "SENSE", "SEVEN", "SHADE", "SHAKE", "SHAPE", "SHARE", "SHARP", "SHEEP",
        "SHEET", "SHELF", "SHELL", "SHIFT", "SHINE", "SHIRT", "SHOCK", "SHOOK",
        "SHOOT", "SHORE", "SHORT", "SIGHT", "SILLY", "SKIFF", "SKILL", "SLEEK",
        "SLEEP", "SLIDE", "SMALL", "SMART", "SMELL", "SMILE", "SMOKE", "SNAKE",
        "SNIFF", "SOGGY", "SOLID", "SOLVE", "SORRY", "SOUND", "SOUTH", "SPACE",
        "SPARE", "SPEAK", "SPEED", "SPELL", "SPEND", "SPICE", "SPLIT", "SPOOK",
        "SPOOL", "SPOON", "SPORT", "STACK", "STAFF", "STAGE", "STAMP", "STAND",
        "STARE", "START", "STATE", "STEAM", "STEEL", "STEEP", "STICK", "STIFF",
        "STILL", "STONE", "STOOD", "STOOL", "STORE", "STORM", "STORY", "STOVE",
        "STRAW", "STUDY", "STYLE", "SUGAR", "SUNNY", "SWEET", "SWING", "SWORD",
        "TABLE", "TASTE", "TEACH", "TEETH", "THANK", "THEME", "THICK", "THING",
        "THINK", "THIRD", "THREE", "THROW", "TIGER", "TIGHT", "TITLE", "TODAY",
        "TOOTH", "TOPIC", "TOTAL", "TOUCH", "TOUGH", "TOWER", "TRACK", "TRADE",
        "TRAIL", "TRAIN", "TREAT", "TREND", "TRIAL", "TRIBE", "TRICK", "TRUCK",
        "TRUSS", "TRUST", "TRUTH", "TUMMY", "TWEET", "TWICE", "TWIST", "UNCLE",
        "UNDER", "UNION", "UNITE", "UNTIL", "UPPER", "URBAN", "USUAL", "VALID",
        "VALUE", "VIDEO", "VILLA", "VISIT", "VIVID", "VOICE", "WAGON", "WATCH",
        "WATER", "WEEDY", "WHALE", "WHEAT", "WHEEL", "WHERE", "WHICH", "WHILE",
        "WHITE", "WHOLE", "WOMAN", "WOODY", "WORLD", "WORRY", "WORTH", "WRITE",
        "WRONG", "YIELD", "YOUNG", "YOUTH", "YUMMY" };

    private Random generator;

    /**
     * Constructs a word bank with its own random number generator.
     */
    public WordBank()
    {
        generator = new Random();
    }

    /**
     * @return how many words the bank holds
     */
    public int size()
    {
        return WORDS.length;
    }

    /**
     * @param index a position from 0 to size() - 1
     * @return the word stored at that position
     */
    public String get(int index)
    {
        return WORDS[index];
    }

    /**
     * @return one word chosen at random from the bank
     */
    public String pick()
    {
        return WORDS[generator.nextInt(WORDS.length)];
    }
}
