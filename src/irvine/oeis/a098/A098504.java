package irvine.oeis.a098;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a008.A008289;

/**
 * A098504 Number of compositions of n such that every part occurs with the same multiplicity.
 * @author Gregory Morse
 */
public class A098504 extends Sequence0 {

  private final A008289 mQ = new A008289();
  private int mN = -1;

  /**
   * Count words with a common multiplicity.
   * @param n sum of the distinct parts
   * @param m multiplicity of each part
   * @return count
   */
  protected Z count(final int n, final int m) {
    Z total = Z.ZERO;
    Z ways = Z.ONE;
    for (int k = 1; (long) k * (k + 1) <= 2L * n; ++k) {
      ways = ways.multiply(Binomial.binomial((long) m * k, m));
      total = total.add(ways.multiply(mQ.a(n, k)));
    }
    return total;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    Z total = Z.ZERO;
    for (final Z d : Jaguar.factor(mN).divisors()) {
      final int m = d.intValueExact();
      total = total.add(count(mN / m, m));
    }
    return total;
  }
}
