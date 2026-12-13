package irvine.oeis.a283;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A283192 Lexicographically earliest sequence of distinct terms such that the derived sequence s(n)=CarrylessSum{k=1..n}a(k) contains only distinct terms, where CarrylessSum is the analog of summation for carryless addition.
 * @author Gregory Morse
 */
public class A283192 extends Sequence1 {

  private static final int ALL_DIGITS = (1 << 10) - 1;

  private static final class Node {
    private final Node[] mChildren;
    private int mMask = 0;

    private Node(final boolean leaf) {
      mChildren = leaf ? null : new Node[10];
    }

    private Node child(final int digit) {
      return mChildren[digit];
    }
  }

  private static final Node FULL = new Node(true);

  private char[] mSum = {'0'};
  private char[] mValue = {'0'};
  private Node mTerms = insert(null, mValue, 0); // Exclude the term 0.
  private Node mSums = null; // The empty partial sum is not a term.

  private static Node insert(final Node old, final char[] digits, final int k) {
    final boolean leaf = k == digits.length - 1;
    final Node node = old == null ? new Node(leaf) : old;
    final int d = digits[k] - '0';
    if (leaf) {
      node.mMask |= 1 << d;
    } else {
      node.mChildren[d] = insert(node.mChildren[d], digits, k + 1);
      if (node.mChildren[d] == FULL) {
        node.mMask |= 1 << d;
      }
    }
    return node.mMask == ALL_DIGITS ? FULL : node;
  }

  private static Node widen(final Node old) {
    final Node node = new Node(false);
    node.mChildren[0] = old;
    if (old == FULL) {
      node.mMask = 1;
    }
    return node;
  }

  private boolean search(final Node terms, final Node sums, final int k) {
    if (terms == FULL || sums == FULL) {
      return false;
    }
    if (terms == null && sums == null) {
      Arrays.fill(mValue, k, mValue.length, '0');
      return true;
    }
    // Digitwise addition permutes the children of the sums trie. Traverse
    // unchanged term digits in increasing order for the least valid value.
    final int s = mSum[k] - '0';
    if (k == mValue.length - 1) {
      final int taken = terms == null ? 0 : terms.mMask;
      final int seen = sums == null ? 0 : sums.mMask;
      final int available = ALL_DIGITS & ~(taken | (seen >>> s) | (seen << (10 - s)));
      if (available == 0) {
        return false;
      }
      mValue[k] = (char) ('0' + Integer.numberOfTrailingZeros(available));
      return true;
    }
    for (int d = 0; d < 10; ++d) {
      final Node t = terms == null ? null : terms.child(d);
      final Node u = sums == null ? null : sums.child((d + s) % 10);
      if (search(t, u, k + 1)) {
        mValue[k] = (char) ('0' + d);
        return true;
      }
    }
    return false;
  }

  /**
   * Return the most recently accepted partial carryless sum.
   * @return partial sum
   */
  protected Z partialSum() {
    return new Z(new String(mSum));
  }

  @Override
  public Z next() {
    while (!search(mTerms, mSums, 0)) {
      final char[] widened = new char[mSum.length + 1];
      widened[0] = '0';
      System.arraycopy(mSum, 0, widened, 1, mSum.length);
      mSum = widened;
      mValue = new char[mSum.length];
      mTerms = widen(mTerms);
      mSums = widen(mSums);
    }
    mTerms = insert(mTerms, mValue, 0);
    for (int k = 0; k < mSum.length; ++k) {
      mSum[k] = (char) ('0' + (mSum[k] + mValue[k] - 2 * '0') % 10);
    }
    mSums = insert(mSums, mSum, 0);
    return new Z(new String(mValue));
  }
}
