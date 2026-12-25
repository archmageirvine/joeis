package irvine.oeis.recur;

import java.util.BitSet;

import irvine.math.z.Z;

/**
 * Cached membership and pair tests for the ordinary Ulam numbers.
 * @author Gregory Morse
 */
public class UlamMembership {

  private final KSumUlam mUlam = new KSumUlam(2);
  private final BitSet mMembers = new BitSet();
  private int mLast = 0;

  private void advance(final int n) {
    while (mLast < n) {
      mLast = mUlam.next().intValueExact();
      mMembers.set(mLast);
    }
  }

  /**
   * Test membership.
   * @param n number to test
   * @return true if the number is an Ulam number
   */
  public boolean contains(final Z n) {
    final int k = n.intValueExact();
    advance(k);
    return k > 0 && mMembers.get(k);
  }

  /**
   * Count ordered Ulam pairs, allowing equal summands.
   * @param n sum
   * @return number of ordered pairs
   */
  public Z orderedPairs(final long n) {
    final int k = Math.toIntExact(n);
    advance(k);
    long count = 0;
    for (int j = mMembers.nextSetBit(1); j >= 0 && j <= k / 2; j = mMembers.nextSetBit(j + 1)) {
      if (mMembers.get(k - j)) {
        count += j == k - j ? 1 : 2;
      }
    }
    return Z.valueOf(count);
  }

  /**
   * Test for at least the specified number of unordered pairs of different Ulam numbers.
   * @param n sum
   * @param minimum desired number of pairs
   * @return true if enough pairs exist
   */
  public boolean hasPairs(final long n, final int minimum) {
    final int k = Math.toIntExact(n);
    advance(k);
    int count = 0;
    for (int j = mMembers.nextSetBit(1); j >= 0 && j < k - j; j = mMembers.nextSetBit(j + 1)) {
      if (mMembers.get(k - j) && ++count >= minimum) {
        return true;
      }
    }
    return false;
  }
}
