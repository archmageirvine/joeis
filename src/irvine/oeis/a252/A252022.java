package irvine.oeis.a252;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A252022 Lexicographically earliest permutation of the positive integers, such that no carry occurs when adjacent terms are added in decimal representation.
 * @author Gregory Morse
 */
public class A252022 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mLeast = 1;
  private int mPrev = 0;

  // If a digit would cause a carry, skip to the next block with that digit zero.
  private int advance(final int k) {
    long block = 1;
    int next = k;
    for (int a = mPrev, b = k; a != 0 && b != 0; a /= 10, b /= 10) {
      block *= 10;
      if (a % 10 + b % 10 >= 10) {
        next = Math.toIntExact((k / block + 1) * block);
      }
    }
    return next;
  }

  @Override
  public Z next() {
    int k = mLeast;
    for (int t = advance(k); t != k; t = advance(k)) {
      k = mUsed.nextClearBit(t);
    }
    mUsed.set(k);
    mLeast = mUsed.nextClearBit(mLeast);
    mPrev = k;
    return Z.valueOf(k);
  }
}
