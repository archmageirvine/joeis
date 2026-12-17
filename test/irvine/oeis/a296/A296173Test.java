package irvine.oeis.a296;

import irvine.math.z.Z;
import junit.framework.TestCase;

/**
 * Check the logarithm by differentiating its exponential.
 * @author Gregory Morse
 */
public class A296173Test extends TestCase {

  public void testLog() {
    final A296172 exp = new A296172();
    final A296173 log = new A296173();
    final Z[] a = new Z[11];
    final Z[] b = new Z[11];
    a[0] = exp.next();
    for (int n = 1; n < a.length; ++n) {
      b[n] = log.next();
      a[n] = exp.next();
      Z sum = Z.ZERO;
      Z factor = Z.ONE;
      for (int k = 1; k <= n; ++k) {
        sum = sum.add(a[n - k].multiply(factor).multiply(b[k]).multiply(k));
        factor = factor.multiply(n - k);
      }
      assertEquals(a[n], sum);
    }
  }
}
