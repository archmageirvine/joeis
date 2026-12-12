package irvine.oeis.a344;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a108.A108951;
import junit.framework.TestCase;

/**
 * Compare the reduced ratios against the inflated integers themselves.
 * @author Gregory Morse
 */
public class PrimorialRecordsTest extends TestCase {

  public void testReducedRatio() {
    final Sequence a = new A344698();
    final Sequence b = new A344699();
    final Sequence inflation = new A108951();
    for (int n = 1; n <= 120; ++n) {
      final Z value = inflation.next();
      final Z sigma = Functions.SIGMA1.z(value);
      final Z psi = Functions.DEDEKIND_PSI.z(value);
      final Z common = sigma.gcd(psi);
      assertEquals(sigma.divide(common), a.next());
      assertEquals(psi.divide(common), b.next());
    }
  }
}
