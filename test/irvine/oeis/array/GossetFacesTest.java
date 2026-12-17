package irvine.oeis.array;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a321.A321635;
import irvine.oeis.a321.A321636;
import irvine.oeis.a321.A321637;
import irvine.oeis.a321.A321638;
import irvine.oeis.a321.A321639;
import irvine.oeis.a321.A321640;
import irvine.oeis.a321.A321641;
import irvine.oeis.a321.A321642;
import junit.framework.TestCase;

/**
 * Check the Euler relation and termination for all ring choices.
 * @author Gregory Morse
 */
public class GossetFacesTest extends TestCase {

  private void check(final Sequence seq, final int rank) {
    assertEquals(0, seq.getOffset());
    Z sum = Z.ZERO;
    for (int j = 0; j < rank; ++j) {
      sum = seq.next().subtract(sum);
    }
    assertEquals(Z.valueOf(rank % 2 == 0 ? 0 : 2), sum);
    assertNull(seq.next());
  }

  public void testEuler() {
    check(new A321635(), 6);
    check(new A321636(), 6);
    check(new A321637(), 7);
    check(new A321638(), 8);
    check(new A321639(), 7);
    check(new A321640(), 8);
    check(new A321641(), 7);
    check(new A321642(), 8);
  }
}
