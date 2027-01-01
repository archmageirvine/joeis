package irvine.oeis.a099;

import java.util.Arrays;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A099304 Least k &gt; 0 such that (n+k)' = n' + k', where n' denotes the arithmetic derivative of n.
 * @author Gregory Morse
 */
public class A099304 extends Sequence1 {

  private long[] mDerivatives = new long[2];
  private int mN = 0;

  /**
   * Cached arithmetic derivative.
   * @param n argument
   * @return arithmetic derivative
   */
  protected long derivative(final int n) {
    while (n >= mDerivatives.length) {
      final int low = mDerivatives.length;
      mDerivatives = Arrays.copyOf(mDerivatives, Math.multiplyExact(low, 2));
      for (int k = low; k < mDerivatives.length; ++k) {
        final int p = Functions.LPF.i(k);
        mDerivatives[k] = k / p + p * mDerivatives[k / p];
      }
    }
    return mDerivatives[n];
  }

  @Override
  public Z next() {
    final long d = derivative(++mN);
    int k = 1;
    while (derivative(mN + k) != d + derivative(k)) {
      ++k;
    }
    return Z.valueOf(k);
  }
}
