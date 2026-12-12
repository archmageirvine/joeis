package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * Words having every prefix sum within a given number of standard deviations of its mean.
 * @author Gregory Morse
 */
public class PartialSumDeviationSequence extends AbstractSequence {

  /** Select a row, column, or the whole array. */
  protected enum Mode {
    LENGTH, ALPHABET, ARRAY
  }

  private static final class Walk {
    private final int mK;
    private final int mSquared;
    private final Z mVarianceFactor;
    private final List<Z> mTotals = new ArrayList<>(List.of(Z.ONE));
    private Z[] mWays = {Z.ONE};
    private long mFirst = 0;

    private Walk(final int k, final int squared) {
      mK = k;
      mSquared = squared;
      mVarianceFactor = Z.valueOf(k).multiply(k + 2L);
    }

    private Z get(final long sum) {
      final long k = sum - mFirst;
      return 0 <= k && k < mWays.length ? mWays[(int) k] : Z.ZERO;
    }

    private void advance() {
      final int j = mTotals.size();
      final long twiceMean = (long) j * mK;
      // Uniform steps 0..k have variance k(k+2)/12.
      // Thus 3*(2*sum - j*k)^2 <= squared*j*k*(k+2).
      final long radius = Functions.SQRT.z(mVarianceFactor.multiply(j).multiply(mSquared).divide(3)).longValueExact();
      final long lo = Math.max(0, twiceMean - radius + 1) / 2;
      final long hi = Math.min(twiceMean, (twiceMean + radius) / 2);
      final Z[] next = new Z[Math.toIntExact(hi - lo + 1)];
      Z window = Z.ZERO;
      for (long s = Math.max(mFirst, lo - mK); s <= Math.min(lo, mFirst + mWays.length - 1); ++s) {
        window = window.add(get(s));
      }
      Z total = Z.ZERO;
      for (int i = 0; i < next.length; ++i) {
        next[i] = window;
        total = total.add(window);
        window = window.add(get(lo + i + 1)).subtract(get(lo + i - mK));
      }
      mFirst = lo;
      mWays = next;
      mTotals.add(total);
    }

    private Z count(final long length) {
      while (mTotals.size() <= length) {
        advance();
      }
      return mTotals.get(Math.toIntExact(length));
    }
  }

  private final Sequence mSeq;

  /**
   * Construct the partial-sum counts.
   * @param squared square of the allowed number of standard deviations
   * @param size fixed length or largest letter, ignored for the array
   * @param mode choice of indices
   */
  protected PartialSumDeviationSequence(final int squared, final int size, final Mode mode) {
    super(1);
    if (mode == Mode.LENGTH) {
      mSeq = new LambdaSequence(1, k -> new Walk(Math.toIntExact(k), squared).count(size));
    } else if (mode == Mode.ALPHABET) {
      mSeq = new LambdaSequence(1, new Walk(size, squared)::count);
    } else {
      final Map<Integer, Walk> columns = new HashMap<>();
      mSeq = new LambdaArray(1, 1, 1, -1, (n, k) -> columns.computeIfAbsent(k, x -> new Walk(x, squared)).count(n));
    }
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
