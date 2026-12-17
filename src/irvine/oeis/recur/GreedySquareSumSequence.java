package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.Collections;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * Increasing greedy sequences avoiding sums of squares of earlier terms.
 * @author Gregory Morse
 */
public class GreedySquareSumSequence extends Sequence1 implements DirectSequence {

  private final ArrayList<Z> mTerms = new ArrayList<>();
  private final int mCount;
  private final boolean mRepeat;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param first first term
   * @param second second term
   * @param count number of summands
   * @param repeat whether indices may repeat
   */
  protected GreedySquareSumSequence(final int first, final int second, final int count, final boolean repeat) {
    mTerms.add(Z.valueOf(first));
    mTerms.add(Z.valueOf(second));
    mCount = count;
    mRepeat = repeat;
  }

  private boolean forbidden(final Z n, final int count, final int start) {
    if (count == 1) {
      final Z root = n.sqrt();
      return root.square().equals(n) && Collections.binarySearch(mTerms, root) >= start;
    }
    for (int k = start; k < mTerms.size(); ++k) {
      final Z square = mTerms.get(k).square();
      if (square.multiply(count).compareTo(n) > 0) {
        break;
      }
      if (forbidden(n.subtract(square), count - 1, mRepeat ? k : k + 1)) {
        return true;
      }
    }
    return false;
  }

  @Override
  public Z a(final long n) {
    final int index = Math.toIntExact(n) - 1;
    while (mTerms.size() <= index) {
      Z t = mTerms.get(mTerms.size() - 1);
      do {
        t = t.add(1);
      } while (forbidden(t, mCount, 0));
      mTerms.add(t);
    }
    return mTerms.get(index);
  }

  @Override
  public Z a(final Z n) {
    return a(n.intValueExact());
  }

  @Override
  public Z next() {
    return a(++mN);
  }
}
