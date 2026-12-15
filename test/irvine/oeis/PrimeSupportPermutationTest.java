package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a284.A284571;
import irvine.oeis.a284.A284572;
import irvine.oeis.a285.A285111;
import irvine.oeis.a285.A285112;
import irvine.oeis.a285.A285321;
import junit.framework.TestCase;

/**
 * Test the prime-support permutations and the successor triangle.
 * @author Gregory Morse
 */
public class PrimeSupportPermutationTest extends TestCase {

  private void check(final A284571 f, final A284572 g) {
    for (int k = g.getOffset(); k < 100; ++k) {
      assertEquals(Z.valueOf(k), f.a(g.a(k)));
    }
  }

  public void testInverse() {
    check(new A284571(), new A284572());
    check(new A285111(), new A285112());
  }

  public void testTriangle() {
    final Sequence seq = new A285321();
    for (final int n : new int[] {2, 3, 4, 6, 9, 8, 5, 12, 27, 16}) {
      assertEquals(Z.valueOf(n), seq.next());
    }
  }
}
