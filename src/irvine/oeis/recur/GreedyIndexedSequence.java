package irvine.oeis.recur;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.util.array.DynamicIntArray;

/**
 * Select the least unused integer satisfying a condition on its index and earlier terms.
 * @author Gregory Morse
 */
public abstract class GreedyIndexedSequence extends AbstractSequence {

  private final BitSet mUsed = new BitSet();
  private final DynamicIntArray mTerms = new DynamicIntArray();
  private int mLeast;
  private int mN;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param first least allowed term
   */
  protected GreedyIndexedSequence(final int offset, final int first) {
    super(offset);
    mN = offset;
    mLeast = first;
  }

  /** Return an earlier term by its original index. */
  protected final int term(final int n) {
    return mTerms.get(n);
  }

  /** Test candidate k at index n. */
  protected abstract boolean accept(int n, int k);

  @Override
  public Z next() {
    int k = mLeast;
    while (!accept(mN, k)) {
      k = mUsed.nextClearBit(Math.incrementExact(k));
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mTerms.set(mN++, k);
    return Z.valueOf(k);
  }
}
