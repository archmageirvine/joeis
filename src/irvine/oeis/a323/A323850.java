package irvine.oeis.a323;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence2;

/**
 * A323850 Irregular triangle read by rows: T(n,k) (n&gt;=2, 0&lt;=k&lt;=n) = total number of unbranched k-catapolyheptagons with k pentagons and n-k heptagons.
 * @author Gregory Morse
 */
public class A323850 extends Sequence2 {

  private int mN = 2;
  private int mK = -1;

  // Interior heptagons have four possible turns, pentagons two.
  private static Z turns(final int n, final int k) {
    return k < 0 || k > n ? Z.ZERO : Binomial.binomial(n, k).shiftLeft(2L * n - k);
  }

  // Burnside on the chain and its reverse, with and without reflection.
  // Subtract the symmetric contribution instead for asymmetric chains.
  protected static Z count(final int n, final int k, final boolean asymmetric) {
    if (n == 2) {
      return asymmetric ? Z.ZERO : Z.ONE;
    }
    final int m = n - 2;
    final Z all = turns(m, k).add(turns(m, k - 1).multiply2()).add(turns(m, k - 2));
    // The terminals must agree. For odd n only one reversal fixes
    // the middle turn, whose polygon type is determined by k mod 2.
    final Z half = turns(m / 2, k / 2).add(turns(m / 2, k / 2 - 1));
    final Z fixed = (n & 1) != 0 ? half.shiftLeft(2 - (k & 1)) : (k & 1) == 0 ? half.multiply2() : Z.ZERO;
    return all.signedAdd(!asymmetric, fixed).divide(4);
  }

  @Override
  public Z next() {
    if (++mK > mN) {
      ++mN;
      mK = 0;
    }
    return count(mN, mK, false);
  }
}
