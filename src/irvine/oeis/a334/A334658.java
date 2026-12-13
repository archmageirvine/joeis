package irvine.oeis.a334;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A334658 Triangular array read by rows.  T(n,k) is the number of length n words on alphabet {0,1} with k maximal runs of 0's having length 2 or more, n&gt;=0, 0&lt;=k&lt;=nearest integer to n/3.
 * @author Gregory Morse
 */
public class A334658 extends Sequence0 {

  private int mN = 0;
  private int mK = 0;

  @Override
  public Z next() {
    Z sum = Z.ZERO;
    // In the gaps between ones, choose the long runs and the singleton zeros.
    for (int ones = Math.max(0, mK - 1); ones <= mN - 2 * mK; ++ones) {
      final int gaps = ones + 1;
      if (mK == 0) {
        sum = sum.add(Functions.BINOMIAL.z(gaps, mN - ones));
      } else {
        Z count = Z.ZERO;
        final int remaining = mN - ones - 2 * mK;
        for (int single = 0; single <= Math.min(gaps - mK, remaining); ++single) {
          count = count.add(Functions.BINOMIAL.z(gaps - mK, single)
            .multiply(Functions.BINOMIAL.z(remaining - single + (long) mK - 1, mK - 1)));
        }
        sum = sum.add(Functions.BINOMIAL.z(gaps, mK).multiply(count));
      }
    }
    if (3L * ++mK > mN + 1L) {
      ++mN;
      mK = 0;
    }
    return sum;
  }
}
