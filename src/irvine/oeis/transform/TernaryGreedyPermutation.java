package irvine.oeis.transform;

import java.util.Map;
import java.util.TreeMap;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Greedy lists of distinct nonnegative integers with a balanced-ternary compatibility condition.
 * @author Gregory Morse
 */
public class TernaryGreedyPermutation extends Sequence0 {

  private final int mMode;
  private final TreeMap<Integer, Z> mUnused = new TreeMap<>();
  private long mN = -1;
  private long mState = 0;
  private int mCandidate = 0;

  /**
   * Construct the selected greedy list.
   * @param mode 0 for the index, 1 for the last term, 2 for the running sum
   */
  protected TernaryGreedyPermutation(final int mode) {
    mMode = mode;
  }

  @Override
  public Z next() {
    ++mN;
    final long target = mMode == 0 ? mN : mState;
    final Z flags = BalancedTernaryArithmetic.flags(target);
    int k = -1;
    for (final Map.Entry<Integer, Z> e : mUnused.entrySet()) {
      if (e.getValue().and(flags).isZero()) {
        k = e.getKey();
        break;
      }
    }
    if (k >= 0) {
      mUnused.remove(k);
    } else {
      while (true) {
        k = mCandidate++;
        final Z digits = BalancedTernaryArithmetic.flags(k);
        if (digits.and(flags).isZero()) {
          break;
        }
        mUnused.put(k, digits);
      }
    }
    mState = mMode == 2 ? mState + k : k;
    return Z.valueOf(k);
  }
}
