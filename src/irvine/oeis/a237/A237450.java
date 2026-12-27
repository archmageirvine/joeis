package irvine.oeis.a237;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A237450 Triangle read by rows, T(n,k) = !n + (k-1)*(n-1)!, with n&gt;=1, 1&lt;=k&lt;=n; Position of the first n-letter permutation beginning with number k in the list of lexicographically sorted permutations A030299.
 * @author Gregory Morse
 */
public class A237450 extends Sequence1 {

  private long mN = 0;
  private long mK = 0;
  private Z mFactorial = Z.ONE;
  private Z mLeft = Z.ZERO;

  @Override
  public Z next() {
    if (mK == mN) {
      if (mN > 0) {
        mFactorial = mFactorial.multiply(mN);
      }
      ++mN;
      mLeft = mLeft.add(mFactorial);
      mK = 0;
    }
    return mLeft.add(mFactorial.multiply(mK++));
  }
}
