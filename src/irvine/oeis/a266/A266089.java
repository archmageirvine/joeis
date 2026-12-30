package irvine.oeis.a266;

import java.util.HashMap;
import java.util.Map;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A266089 Lexicographically smallest permutation of natural numbers such that in binary representation the number of ones of adjacent terms differ exactly by one.
 * @author Gregory Morse
 */
public class A266089 extends Sequence0 {

  private final Map<Integer, Z> mNext = new HashMap<>();
  private int mWeight = -1;

  private Z candidate(final int k) {
    return mNext.computeIfAbsent(k, j -> Z.ONE.shiftLeft(j).subtract(1));
  }

  @Override
  public Z next() {
    if (mWeight < 0) {
      mWeight = 0;
      return Z.ZERO;
    }
    final Z up = candidate(mWeight + 1);
    final Z t = mWeight > 1 ? up.min(candidate(mWeight - 1)) : up;
    mWeight = t.bitCount();
    mNext.put(mWeight, Functions.SWIZZLE.z(t));
    return t;
  }
}
