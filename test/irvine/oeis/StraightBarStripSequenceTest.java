package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a251.A251073;
import junit.framework.TestCase;

public class StraightBarStripSequenceTest extends TestCase {

  public void testTrominoes() {
    final Sequence strip = new StraightBarStripSequence(9, 3);
    final Sequence reference = new A251073();
    for (int k = 0; k < 30; ++k) {
      assertEquals(reference.next(), strip.next());
    }
  }

  public void testSingleRow() {
    final Sequence strip = new StraightBarStripSequence(1, 5);
    for (int k = 0; k < 21; ++k) {
      assertEquals(k % 5 == 0 ? Z.ONE : Z.ZERO, strip.next());
    }
  }
}
