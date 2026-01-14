public class DrumFactory{
   
    public Sound createDrum(String type) {     
        Sound drum = null;
        switch(type) {
            case "bass":
                drum = new BassDrum();
                break;
            case "snare":
                drum = new SnareDrum();
                break;
            case "hi-hat":
                drum = new HiHat();
                break;
            // Error case
            default:
                throw new IllegalArgumentException("Unsupported drum type: " + type);
        }
        return drum;
    }
}