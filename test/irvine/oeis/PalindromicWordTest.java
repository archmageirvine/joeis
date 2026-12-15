package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a260.A260455;
import junit.framework.TestCase;

/**
 * Compare the incremental construction with repeated word reversal.
 * @author Gregory Morse
 */
public class PalindromicWordTest extends TestCase {

  private void check(final Sequence seq, final String initial, final boolean alternate) {
    final StringBuilder word = new StringBuilder(initial);
    for (int i = 0; i < 10; ++i) {
      final StringBuilder mirror = new StringBuilder(word).reverse();
      if (!alternate) {
        word.append(word.charAt(i));
      } else if ((i & 1) == 0) {
        word.append('1');
      }
      word.append(mirror);
    }
    for (int i = 0; i < word.length(); ++i) {
      assertEquals(Z.valueOf(word.charAt(i) - '0'), seq.next());
    }
  }

  public void testWords() {
    check(new PalindromicWord(2, 1, 3), "213", false);
    check(new A260455(), "0", true);
  }
}
