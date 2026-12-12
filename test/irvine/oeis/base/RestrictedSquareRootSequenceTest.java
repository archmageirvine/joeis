package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a058.A058419;
import irvine.oeis.a058.A058420;

import junit.framework.TestCase;

public class RestrictedSquareRootSequenceTest extends TestCase {

  public void testAgainstLiteralSquares() {
    final Sequence seq = new RestrictedSquareRootSequence(1, 0, 1, 4, 9);
    int count = 0;
    for (long n = 1; n < 10000; ++n) {
      if (n % 10 != 0 && Long.toString(n * n).matches("[0149]+")) {
        assertEquals(Z.valueOf(n), seq.next());
        ++count;
      }
    }
    assertTrue(count > 10);
    assertTrue(seq.next().compareTo(Z.valueOf(10000)) >= 0);
  }

  public void testSquareTransform() {
    final Sequence root = new A058419();
    final Sequence square = new A058420();
    for (int k = 0; k < 2; ++k) {
      assertEquals(root.next().square(), square.next());
    }
  }
}
