package irvine.oeis;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a325.A325793;
import irvine.oeis.a326.A326149;
import irvine.oeis.a326.A326153;
import irvine.oeis.a326.A326154;
import junit.framework.TestCase;

/**
 * Check alignment of filtered and transformed prime-index sequences.
 * @author Gregory Morse
 */
public class PrimeIndexAggregateTest extends TestCase {

  public void testFiltersAndRatio() {
    final Sequence productMultiple = new A326149();
    final Sequence divisorEquality = new A325793();
    final Sequence numerator = new A326153();
    final Sequence denominator = new A326154();
    for (long n = 2; n <= 256; ++n) {
      final FactorSequence fs = Jaguar.factor(n);
      Z sum = Z.ZERO;
      Z product = Z.ONE;
      long divisors = 1;
      for (final Z p : fs.toZArray()) {
        final Z index = Functions.PRIME_PI.z(p);
        final int exponent = fs.getExponent(p);
        sum = sum.add(index.multiply(exponent));
        product = product.multiply(index.pow(exponent));
        divisors *= exponent + 1L;
      }
      if (product.mod(sum).isZero()) {
        assertEquals(Z.valueOf(n), productMultiple.next());
      }
      if (sum.equals(Z.valueOf(divisors))) {
        assertEquals(Z.valueOf(n), divisorEquality.next());
      }
      final Q ratio = new Q(product, sum);
      assertEquals(ratio.num(), numerator.next());
      assertEquals(ratio.den(), denominator.next());
    }
    assertTrue(productMultiple.next().compareTo(Z.valueOf(256)) > 0);
    assertTrue(divisorEquality.next().compareTo(Z.valueOf(256)) > 0);
  }
}
