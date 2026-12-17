package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a020.A020576;
import irvine.oeis.prime.PrimeDivisorClosure;
import junit.framework.TestCase;

/**
 * Tests the corresponding class.
 * @author Gregory Morse
 */
public class PrimeDivisorClosureTest extends TestCase {

  private void check(final Sequence seq, final int... expected) {
    for (final int n : expected) {
      assertEquals(Z.valueOf(n), seq.next());
    }
    assertNull(seq.next());
  }

  public void testClosure() {
    check(new PrimeDivisorClosure(1, 10), 3, 7, 11, 13, 17, 23);
    check(new PrimeDivisorClosure(2, 1), 3, 5, 7, 11, 13, 19, 23, 47);
    check(new PrimeDivisorClosure(2, 3), 3);
    check(new PrimeDivisorClosure(1, 2), 2);
  }

  public void testCommonOrbit() {
    final A020576 seq = new A020576();
    assertEquals(Z.FIVE, seq.a(1));
    check(seq, 5, 13, 29, 61);
  }
}
