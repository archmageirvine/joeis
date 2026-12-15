package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.IntPredicate;

import irvine.math.function.Functions;
import irvine.math.z.Z;

/**
 * Compositions into distinct members of an increasing sequence of allowed parts.
 * @author Gregory Morse
 */
public class DistinctPartCompositions extends Sequence0 {

  private final Sequence mSource;
  private final IntPredicate mLength;
  private final List<Integer> mParts = new ArrayList<>();
  private Z mNext;
  private Z[] mTerms = new Z[0];
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param source increasing sequence of positive parts
   * @param length allowed numbers of parts
   */
  protected DistinctPartCompositions(final Sequence source, final IntPredicate length) {
    mSource = source;
    mNext = source.next();
    mLength = length;
  }

  /**
   * Construct the sequence with unrestricted length.
   * @param source increasing sequence of positive parts
   */
  protected DistinctPartCompositions(final Sequence source) {
    this(source, k -> true);
  }

  private void expand(final int limit) {
    while (mNext != null && mNext.compareTo(limit) <= 0) {
      mParts.add(mNext.intValueExact());
      mNext = mSource.next();
    }
    // The lightest k parts give a lower bound for a subset of size k.
    int length = 0;
    int sum = 0;
    while (length < mParts.size() && mParts.get(length) <= limit - sum) {
      sum += mParts.get(length++);
    }
    final Z[][] sets = new Z[length + 1][limit + 1];
    final int[] min = new int[length + 1];
    final int[] max = new int[length + 1];
    sets[0][0] = Z.ONE;
    int seen = 0;
    for (final int part : mParts) {
      if (++seen <= length) {
        min[seen] = min[seen - 1] + part;
      }
      // Descending length ensures that this part can be used only once.
      for (int k = Math.min(seen, length); k > 0; --k) {
        final int top = Math.min(max[k - 1], limit - part);
        for (int s = min[k - 1]; s <= top; ++s) {
          final Z count = sets[k - 1][s];
          if (count != null) {
            final Z old = sets[k][s + part];
            sets[k][s + part] = old == null ? count : old.add(count);
          }
        }
        max[k] = top + part;
      }
    }
    mTerms = new Z[limit + 1];
    Arrays.fill(mTerms, Z.ZERO);
    for (int k = 0; k <= length; ++k) {
      if (mLength.test(k)) {
        final Z orders = Functions.FACTORIAL.z(k);
        for (int s = min[k]; s <= max[k]; ++s) {
          if (sets[k][s] != null) {
            mTerms[s] = mTerms[s].add(orders.multiply(sets[k][s]));
          }
        }
      }
    }
  }

  @Override
  public Z next() {
    if (++mN == mTerms.length) {
      expand(Math.max(32, 2 * (mN - 1)));
    }
    return mTerms[mN];
  }
}
