package irvine.oeis.a172;

import irvine.factor.util.SegmentedMultiplicativeSieve;
import irvine.math.function.Functions;
import irvine.oeis.SigmaFilterSequence;
import java.util.Arrays;

/**
 * A172466 Numbers n such that sigma(sigma(phi(n))) = sigma(sigma(n)).
 * @author Gregory Morse
 */
public class A172466 extends SigmaFilterSequence {

  private static final int BLOCK_SIZE = 1 << 16;
  private static final int CACHE_LIMIT = 1 << 24;
  private final SegmentedMultiplicativeSieve mPhi = SegmentedMultiplicativeSieve.phi(BLOCK_SIZE);
  private final SegmentedMultiplicativeSieve mSigma = SegmentedMultiplicativeSieve.sigma(BLOCK_SIZE);
  private int[] mValues = new int[1];
  private long mPhiStart;

  private long sigma(final long n) {
    if (n >= CACHE_LIMIT) {
      return Functions.SIGMA1.l(n);
    }
    if (n >= mValues.length) {
      final int oldLength = mValues.length;
      final int newLength = Math.min(CACHE_LIMIT + 1, Math.max((int) n + BLOCK_SIZE, 2 * oldLength));
      final int target = 1 + (newLength - 1 + BLOCK_SIZE - 1) / BLOCK_SIZE * BLOCK_SIZE;
      mValues = Arrays.copyOf(mValues, target);
      for (int start = oldLength; start < target; start += BLOCK_SIZE) {
        mSigma.sieve(start, 1);
        for (int k = 0; k < BLOCK_SIZE; ++k) {
          mValues[start + k] = Math.toIntExact(mSigma.value(k));
        }
      }
    }
    return mValues[(int) n];
  }

  @Override
  protected boolean accept(final long k, final long sigma, final long sopf) {
    if (mPhiStart == 0 || k - mPhiStart >= BLOCK_SIZE) {
      mPhiStart = k;
      mPhi.sieve(k, 1);
    }
    return sigma(sigma(mPhi.value((int) (k - mPhiStart)))) == sigma(sigma);
  }

  /** Construct the sequence. */
  public A172466() {
    super(false);
  }
}
