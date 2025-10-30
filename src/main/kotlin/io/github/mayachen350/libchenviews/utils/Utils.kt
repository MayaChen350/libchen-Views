package io.github.mayachen350.libchenviews.utils

/** Utility function for when validating data.
 *
 * Exemple:
 * ```
 * fun addSubject(content: String) {
 *      content
 *          .cantBe("Empty subject") { isEmpty() }
 *          .cantBe("Subject name too short, 5 min") { length < 5 }
 *
 *      dao.subjectByContent(content)
 *          .cantBe("Subject already existing") { isPresent() }
 *
 *      dao.addSubject(Subject().apply {
 *          this.content = content
 *      })
 * }
 *```
 */
fun <T> T.cantBe(errorMsg: String, condition: T.() -> Boolean): T {
    if (this.condition())
        throw IllegalArgumentException(errorMsg)
    return this
}