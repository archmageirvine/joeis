package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;

/**
 * Subsets of an initial interval admitting distinct binary-index representatives.
 * @author Gregory Morse
 */
public class BinaryIndexSubsets extends Sequence0 {

  /** Conditions on the family of possible sets of representatives. */
  public enum Condition {
    /** At least one choice. */
    POSSIBLE,
    /** No choice. */
    IMPOSSIBLE,
    /** A unique image set, not necessarily a unique assignment. */
    UNIQUE,
    /** Inclusion-maximal independent subset. */
    MAXIMAL
  }

  private final Condition mCondition;
  private final boolean mRequireLast;
  private final int mFirst;
  private int mN = -1;
  private final Map<Set<Integer>, Z> mCounts = new HashMap<>();

  /**
   * Construct the subset counts.
   * @param condition property to count
   * @param first least allowed element
   * @param requireLast require the subset to contain n
   */
  protected BinaryIndexSubsets(final Condition condition, final int first, final boolean requireLast) {
    mCondition = condition;
    mFirst = first;
    mRequireLast = requireLast;
    mCounts.put(Set.of(0), Z.ONE);
  }

  /** Whether the code is a minimal obstruction to distinct representatives. */
  public static boolean minimal(final Z code) {
    if (!new BinarySetSystemSequence.Family(code).representatives().isZero()) {
      return false;
    }
    for (int bit = 0; bit < code.bitLength(); ++bit) {
      if (code.testBit(bit) && new BinarySetSystemSequence.Family(code.clearBit(bit)).representatives().isZero()) {
        return false;
      }
    }
    return true;
  }

  private static Set<Integer> extend(final Set<Integer> images, final int n) {
    final Set<Integer> next = new HashSet<>();
    for (final int used : images) {
      for (int bits = n & ~used; bits != 0; bits &= bits - 1) {
        next.add(used | Integer.lowestOneBit(bits));
      }
    }
    return next;
  }

  @Override
  public Z next() {
    ++mN;
    // Merge subsets having the same possible images, not merely the
    // same number of images. A new element may use any still free bit.
    final Map<Set<Integer>, Z> added = new HashMap<>();
    if (mN >= mFirst) {
      for (final Map.Entry<Set<Integer>, Z> e : mCounts.entrySet()) {
        final Set<Integer> next = extend(e.getKey(), mN);
        if (!next.isEmpty()) {
          added.merge(next, e.getValue(), Z::add);
        }
      }
      added.forEach((s, count) -> mCounts.merge(s, count, Z::add));
    }
    if (mRequireLast && mN < mFirst) {
      return Z.ZERO;
    }
    Z total = Z.ZERO;
    for (final Map.Entry<Set<Integer>, Z> e : (mRequireLast ? added : mCounts).entrySet()) {
      if (mCondition == Condition.UNIQUE && e.getKey().size() != 1) {
        continue;
      }
      // Every unused position can be filled by its singleton power of 2.
      // Thus maximal subsets of 1..n use all positions.
      if (mCondition == Condition.MAXIMAL && !e.getKey().contains(mN == 0 ? 0 : -1 >>> Integer.numberOfLeadingZeros(mN))) {
        continue;
      }
      total = total.add(e.getValue());
    }
    if (mCondition == Condition.IMPOSSIBLE) {
      return Z.ONE.shiftLeft(Math.max(0, mN - mFirst + (mRequireLast ? 0 : 1))).subtract(total);
    }
    return total;
  }
}
