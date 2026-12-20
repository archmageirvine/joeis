package irvine.oeis.a120;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120134 a(n) = 4 + floor(Sum_{k=1..n-1} a(k) / 2).
 * @author Georg Fischer
 */
public class A120134 extends Sequence1 {

  private Z mSum;
  private Z mTerm;
  private final int mDiv;

  /** Construct the sequence. */
  public A120134() {
    this(4, 8, 2);
  }

  /**
   * Generic constructor with parameters
   * @param start value of a(1)
   * @param add add this to the sum
   * @param div divisor
   */
  public A120134(final int start, final int add, final int div) {
    mTerm = Z.valueOf(start);
    mSum = Z.valueOf(add);
    mDiv = div;
  }

  @Override
  public Z next() {
    final Z res = mTerm;
    mSum = mSum.add(res);
    mTerm = mSum.divide(mDiv);
    return res;
  }
}
