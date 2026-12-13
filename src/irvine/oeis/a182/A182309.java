package irvine.oeis.a182;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A182309 Triangle T(n,k) with 2 &lt;= k &lt;= floor(2(n+1)/3) gives the number of length-n binary sequences with exactly k zeros and with length two for the longest run of zeros.
 * @author Gregory Morse
 */
public class A182309 extends AbstractSequence {

  private int mN = 2;
  private int mK = 2;

  /** Construct the sequence. */
  public A182309() {
    super(2);
  }

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    // Choose the double and single zero runs among the gaps around the ones.
    final int gaps = mN - mK + 1;
    for (int d = 1; d <= mK / 2 && d <= gaps; ++d) {
      sum = sum.add(Functions.BINOMIAL.z(gaps, d).multiply(Functions.BINOMIAL.z(gaps - d, mK - 2L * d)));
    }
    if (3L * ++mK > 2L * (mN + 1L)) {
      ++mN;
      mK = 2;
    }
    return sum;
  }
}
