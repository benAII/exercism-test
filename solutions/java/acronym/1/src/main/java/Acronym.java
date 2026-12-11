class Acronym {
    String phrase;

    Acronym(String phrase) {
        // throw new UnsupportedOperationException("Delete this statement and write your own implementation.");
        this.phrase = phrase;
    }

    String get() {
        // throw new UnsupportedOperationException("Delete this statement and write your own implementation.");
        StringBuilder acronym = new StringBuilder();
        boolean wordStart = true;
        for(int i = 0; i < phrase.length(); i++){
            char ch = phrase.charAt(i);
            if(ch == '-' || Character.isWhitespace(ch)){
                wordStart = true;
            }else if(Character.isLetterOrDigit(ch)){
                if(wordStart){
                    acronym.append(ch);
                }
                wordStart =false;
            }
        }
        return acronym.toString().toUpperCase();
    }

}
