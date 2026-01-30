class TestCopyPasteError {
    bool foo(int k) { return true; }
    bool bar(int k) { return true; }

    void stuff() { }

    static readonly int key1 = 3, key2 = 5;

    void bar() {
        if (foo(key1) && bar(key1)) { stuff(); }
        // A COPY_PASTE_ERROR defect occurs here.
        if (foo(key2) && bar(key1)) { stuff(); }
    }

}
