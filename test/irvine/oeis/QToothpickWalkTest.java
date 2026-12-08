package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a211.A211020;
import irvine.oeis.a211.A211021;
import irvine.oeis.a211.A211022;
import irvine.oeis.a211.A211024;
import irvine.oeis.a357.A357434;
import junit.framework.TestCase;

/**
 * Tests for geometric statistics of the Q-toothpick walk.
 * @author Gregory Morse
 */
public class QToothpickWalkTest extends TestCase {

  private static void prefix(final Sequence seq, final long... values) {
    for (final long value : values) {
      assertEquals(Z.valueOf(value), seq.next());
    }
  }

  public void testInitialCircles() {
    prefix(new A211020().skip(10), 0, 1, 1, 2, 2, 3, 3);
    prefix(new A211021(), 11, 13, 15, 34, 41, 65);
    prefix(new A211022(), -6, -4, -2, 0, 2, 6);
  }

  public void testRepeatedNodesAndArcs() {
    prefix(new A211024().skip(9), 45, 55, 59, 71, 79, 93);
    prefix(new A357434().skip(13), 13, 14, 15, 15, 15, 15, 15);
  }
}
