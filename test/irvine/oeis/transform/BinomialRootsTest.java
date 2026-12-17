package irvine.oeis.transform;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import junit.framework.TestCase;

/**
 * Raise the computed roots to their defining powers.
 * @author Gregory Morse
 */
public class BinomialRootsTest extends TestCase {

  private void check(final Sequence seq, final int multiple, final int power, final int degree) {
    final Z[] a = new Z[32];
    for (int k = 0; k < a.length; ++k) {
      a[k] = seq.next();
    }
    final Z[] b = a.clone();
    for (int j = 1; j < degree; ++j) {
      for (int k = b.length - 1; k >= 0; --k) {
        Z sum = Z.ZERO;
        for (int i = 0; i <= k; ++i) {
          sum = sum.add(a[i].multiply(b[k - i]));
        }
        b[k] = sum;
      }
    }
    for (int k = 0; k < b.length; ++k) {
      assertEquals(Binomial.binomial(multiple * k, k).pow(power), b[k]);
    }
  }

  public void testPowers() {
    check(new irvine.oeis.a403.A403423(), 8, 1, 4);
    check(new irvine.oeis.a403.A403424(), 16, 1, 8);
    check(new irvine.oeis.a403.A403425(), 9, 1, 3);
    check(new irvine.oeis.a403.A403426(), 25, 1, 5);
    check(new irvine.oeis.a403.A403472(), 3, 2, 3);
    check(new irvine.oeis.a403.A403473(), 4, 2, 8);
    check(new irvine.oeis.a403.A403474(), 5, 2, 5);
    check(new irvine.oeis.a403.A403475(), 2, 4, 8);
    check(new irvine.oeis.a403.A403545(), 2, 5, 2);
    check(new irvine.oeis.a403.A403546(), 2, 6, 2);
    check(new irvine.oeis.a403.A403547(), 2, 7, 2);
    check(new irvine.oeis.a403.A403548(), 2, 8, 2);
    check(new irvine.oeis.a403.A403549(), 2, 9, 2);
    check(new irvine.oeis.a403.A403550(), 2, 10, 2);
  }
}
