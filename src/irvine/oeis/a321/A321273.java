package irvine.oeis.a321;

import java.util.function.BiFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A321273 Sum over all permutations of [n] of the maximum of the lengths of increasing or decreasing subsequences.
 * @author Gregory Morse
 */
public class A321273 extends Sequence1 {

  private final A321316 mCounts = new A321316();
  private final BiFunction<Integer, Integer, Z> mWeight;
  private int mN = 0;

  protected A321273(final BiFunction<Integer, Integer, Z> weight) {
    mWeight = weight;
  }

  /** Construct the sequence. */
  public A321273() {
    this((w, h) -> Z.valueOf(Math.max(w, h)));
  }

  @Override
  public Z next() {
    ++mN;
    Z sum = Z.ZERO;
    for (int h = 1; h <= mN; ++h) {
      for (int w = (mN - 1) / h + 1; w + h <= mN + 1; ++w) {
        sum = sum.add(mCounts.count(mN, w, h).multiply(mWeight.apply(w, h)));
      }
    }
    return sum;
  }
}
