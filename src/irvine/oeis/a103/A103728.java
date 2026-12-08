package irvine.oeis.a103;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A103728 Coefficients of numerator polynomials of g.f.s for a certain necklace problem involving prime numbers.
 * @author Gregory Morse
 */
public class A103728 extends Sequence1 {
  private final Sequence mPrimes = new A000040();
  private Z mP = Z.ZERO;
  private int mK = 0;

  /**
   * Coefficient in the numerator obtained from the cyclic prime-order cycle index.
   * @param p the prime length
   * @param k the degree
   * @return the numerator coefficient
   */
  public static Z coefficient(final Z p, final int k) {
    final Z pm = p.subtract(1);
    final Z term = pm.multiply(Binomial.binomial(pm, k));
    return ((k & 1) == 0 ? Z.ONE.add(term) : Z.ONE.subtract(term)).divide(p);
  }

  @Override
  public Z next() {
    if (mP.equals(Z.valueOf(mK))) {
      mP = mPrimes.next();
      mK = 0;
    }
    return coefficient(mP, mK++);
  }
}
