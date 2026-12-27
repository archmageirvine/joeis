package irvine.oeis.recur;

import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Counts sums of terms from increasing sequences of nonnegative integers.
 * @author Gregory Morse
 */
public class SparseAdditiveCounts extends AbstractSequence {

  private final boolean mSquarePair;
  private final IntToLongFunction[] mParts;
  private long[] mTerms = new long[1];
  private int mN;

  /**
   * Choose the summands.
   * @param offset first sequence index
   * @param squarePair whether to include a pair of unordered squares
   * @param parts increasing functions specifying the other summands
   */
  public SparseAdditiveCounts(final int offset, final boolean squarePair, final IntToLongFunction... parts) {
    super(offset);
    mN = offset - 1;
    mSquarePair = squarePair;
    mParts = parts.clone();
    mTerms[0] = 1;
    for (final IntToLongFunction part : parts) {
      if (part.applyAsLong(0) != 0) {
        mTerms[0] = 0;
        break;
      }
    }
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      long[] terms = new long[size];
      if (mSquarePair) {
        for (int a = 0; 2L * a * a < size; ++a) {
          for (int b = a; (long) a * a + (long) b * b < size; ++b) {
            ++terms[a * a + b * b];
          }
        }
      } else {
        terms[0] = 1;
      }
      for (final IntToLongFunction part : mParts) {
        final long[] next = new long[size];
        long value;
        for (int k = 0; (value = part.applyAsLong(k)) < size; ++k) {
          final int shift = (int) value;
          for (int n = 0; n < size - shift; ++n) {
            next[n + shift] += terms[n];
          }
        }
        terms = next;
      }
      mTerms = terms;
    }
    return Z.valueOf(mTerms[mN]);
  }
}
