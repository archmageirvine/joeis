package irvine.oeis;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a330.A330723;
import junit.framework.TestCase;

/**
 * Independent rational arithmetic check of A330723.
 * @author Gregory Morse
 */
public class A330723Test extends TestCase {

  public void testLiteralDenominators() {
    final A330723 seq = new A330723();
    Z term = seq.next();
    Q sum = Q.ONE;
    for (long s = 1; s <= 400; ++s) {
      final Q next = sum.add(new Q(1, s * s + 1));
      if (sum.den().equals(next.den())) {
        assertEquals(Z.valueOf(s - 1), term);
        term = seq.next();
      }
      sum = next;
    }
    assertTrue(term.compareTo(Z.valueOf(399)) > 0);
  }
}
