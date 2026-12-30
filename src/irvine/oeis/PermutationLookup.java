package irvine.oeis;

import irvine.util.array.DynamicIntArray;

/**
 * Lazy forward and inverse lookup for a permutation of the positive integers.
 * @author Gregory Morse
 */
public final class PermutationLookup {

  private final Sequence mSeq;
  private final DynamicIntArray mValues = new DynamicIntArray();
  private final DynamicIntArray mPositions = new DynamicIntArray();
  private int mSize = 0;

  /**
   * Construct the lookup.
   * @param seq permutation in order, starting at position one
   */
  public PermutationLookup(final Sequence seq) {
    mSeq = seq;
  }

  private void extend() {
    final int t = mSeq.next().intValueExact();
    mValues.set(++mSize, t);
    mPositions.set(t, mSize);
  }

  /**
   * Return the value at position n.
   * @param n positive index
   * @return permutation value
   */
  public int value(final int n) {
    while (mSize < n) {
      extend();
    }
    return mValues.get(n);
  }

  /**
   * Return the position of a value.
   * @param value positive integer
   * @return inverse permutation value
   */
  public int position(final int value) {
    if (value <= 0) {
      throw new IllegalArgumentException();
    }
    while (mPositions.get(value) == 0) {
      extend();
    }
    return mPositions.get(value);
  }
}
