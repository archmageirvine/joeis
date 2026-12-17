package irvine.oeis.gf;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a156.A156100;
import irvine.oeis.a156.A156101;
import junit.framework.TestCase;

/**
 * Check the logarithmic derivative relation.
 * @author Gregory Morse
 */
public class LogarithmicTriangleTest extends TestCase {

  public void testDerivative() {
    final Sequence f = new A156100();
    final Sequence g = new A156101();
    final Z[] a = new Z[24];
    final Z[] b = new Z[24];
    a[0] = f.next();
    for (int n = 1; n < a.length; ++n) {
      a[n] = f.next();
      b[n] = g.next();
      Z sum = Z.ZERO;
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(a[n - k].multiply(b[k]));
      }
      assertEquals(a[n].multiply(n), sum);
    }
  }

  public void testSigns() {
    final Sequence a = new GeometricFactorLogarithm(true, false);
    final Sequence b = new GeometricFactorLogarithm(false, false);
    assertEquals(a.next(), b.next());
    assertEquals(a.next().add(2), b.next());
  }
}
