override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)

    val layout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(48, 48, 48, 48)
    }
    status = TextView(this).apply { text = "X1on4ik_free loader ready" }
    val btn = Button(this).apply { text = "LOAD" }
    val copyBtn = Button(this).apply { text = "COPY NAME" }

    btn.setOnClickListener { exec.execute { doLoad() } }
    copyBtn.setOnClickListener {
        val cm = getSystemService(CLIPBOARD_SERVICE) as android.content.ClipboardManager
        cm.setPrimaryClip(android.content.ClipData.newPlainText("name", "X1on4ik_free"))
        status.text = "copied: X1on4ik_free"
    }

    layout.addView(status)
    layout.addView(btn)
    layout.addView(copyBtn)
    setContentView(layout)
}
