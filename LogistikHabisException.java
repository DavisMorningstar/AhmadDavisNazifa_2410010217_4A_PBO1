public class LogistikHabisException extends Exception {   // extends Exception = custom exception
    public LogistikHabisException(String pesan) {
        super(pesan);   // kirim pesan ke constructor Exception bawaan
    }
}