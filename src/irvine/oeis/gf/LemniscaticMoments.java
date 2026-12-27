package irvine.oeis.gf;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Signed lemniscatic moments and their reciprocal exponential transforms.
 * @author Gregory Morse
 */
public class LemniscaticMoments extends Sequence0 {

  private final int mExponent;
  private final boolean mAlternating;
  private final ArrayList<Z> mReciprocal = new ArrayList<>();
  private ArrayList<Z> mHeights = new ArrayList<>();
  private int mN = -1;

  /**
   * Construct the transform.
   * @param exponent exponent of the generating function, one of 1, -1, -2
   * @param alternating whether to substitute i*x for x
   */
  protected LemniscaticMoments(final int exponent, final boolean alternating) {
    mExponent = exponent;
    mAlternating = alternating;
    mHeights.add(Z.ONE);
  }

  // Moments of the Stieltjes fraction with weights h^2 for odd h and 2*h^2
  // for even h. For the reciprocal, the weights are -h^2 and h^2.
  private void advance() {
    final ArrayList<Z> next = new ArrayList<>(mHeights.size() + 1);
    for (int h = 0; h <= mHeights.size(); ++h) {
      Z v = h == 0 ? Z.ZERO : mHeights.get(h - 1);
      if (h + 1 < mHeights.size()) {
        final long k = h + 1L;
        final boolean odd = (k & 1) == 1;
        final long w = mExponent > 0 ? (odd ? 1 : 2) : (odd ? -1 : 1);
        v = v.add(mHeights.get(h + 1).multiply(w * k * k));
      }
      next.add(v);
    }
    mHeights = next;
  }

  @Override
  public Z next() {
    ++mN;
    if (mExponent == -2 && (mN & 1) == 1) {
      return Z.ZERO;
    }
    final int n = mExponent == -2 ? mN / 2 : mN;
    if (n > 0) {
      advance();
      advance();
    }
    Z result = mHeights.get(0);
    if (mExponent == -2) {
      mReciprocal.add(result);
      result = Z.ZERO;
      Z binomial = Z.ONE;
      for (int k = 0; k <= n; ++k) {
        result = result.add(binomial.multiply(mReciprocal.get(k)).multiply(mReciprocal.get(n - k)));
        if (k < n) {
          binomial = binomial.multiply(mN - 2L * k).multiply(mN - 2L * k - 1)
            .divide((2L * k + 1) * (2L * k + 2));
        }
      }
    }
    return mAlternating && (n & 1) == 1 ? result.negate() : result;
  }
}
