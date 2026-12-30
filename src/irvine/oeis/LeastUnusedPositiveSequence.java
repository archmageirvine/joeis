package irvine.oeis;

import java.util.BitSet;

import irvine.math.z.Z;

/**
 * Base for greedy permutations that repeatedly use the least available positive integer.
 * @author Gregory Morse
 */
public abstract class LeastUnusedPositiveSequence extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;

  /**
   * Least positive integer not yet used.
   * @return the least unused label
   */
  protected final int leastUnused() {
    return mLeast;
  }

  /**
   * Least unused multiple of a positive integer.
   * @param k factor of the sought label
   * @return least unused multiple
   */
  protected final int leastUnusedMultiple(final int k) {
    return leastUnusedCongruent(0, k);
  }

  /**
   * Least unused positive integer in a residue class.
   * @param residue representative of the class
   * @param k positive modulus
   * @return least unused label congruent to the representative
   */
  protected final int leastUnusedCongruent(final long residue, final int k) {
    int m = Math.addExact(mLeast, Math.floorMod(residue % k - mLeast, k));
    while (mUsed.get(m)) {
      m = Math.addExact(m, k);
    }
    return m;
  }

  /**
   * Choose the next unused integer.
   * @return chosen label
   */
  protected abstract int select();

  @Override
  public Z next() {
    final int t = select();
    mUsed.set(t);
    if (t == mLeast) {
      mLeast = mUsed.nextClearBit(t);
    }
    return Z.valueOf(t);
  }
}
