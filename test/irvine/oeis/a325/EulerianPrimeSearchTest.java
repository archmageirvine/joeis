package irvine.oeis.a325;

import irvine.factor.util.EulerianDivisorSums;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a228.A228058;
import junit.framework.TestCase;

/**
 * Check the generated primes against the original exact Euler candidate scan.
 * @author Gregory Morse
 */
public class EulerianPrimeSearchTest extends TestCase {

  public void testPrefix() {
    final Sequence source = new A228058();
    final Sequence fast = new A325822();
    for (Z n = source.next(); n.compareTo(Z.valueOf(150000)) <= 0; n = source.next()) {
      final Z divisor = Functions.USIGMA1.z(n).subtract(n);
      if (EulerianDivisorSums.nonunitaryComplement(n).mod(divisor).isZero()) {
        assertEquals(n, fast.next());
      }
    }
  }
}
