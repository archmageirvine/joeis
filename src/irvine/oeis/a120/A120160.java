package irvine.oeis.a120;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A120160 a(n) = ceiling(Sum_{i=1..n-1} a(i)/4) for n &gt;= 2 starting with a(1) = 1.
 * @author Georg Fischer
 */
public class A120160 extends Sequence1 {

  private Z mSum;
  private final Z mStart;
  private final Z mDiv;

  /** Construct the sequence. */
  public A120160() {
    this(1, 0, 4);
  }

  /**
   * Generic constructor with parameters
   * @param start value of a(1)
   * @param add add this to the sum (ignored)
   * @param div divisor
   */
  public A120160(final int start, final int add, final int div) {
    mStart = Z.valueOf(start);
    mDiv = Z.valueOf(div);
  }

  @Override
  public Z next() {
    if (mSum == null) {
      mSum = mStart;
      return mStart;
    }
    final Z term = new Q(mSum, mDiv).ceiling();
    mSum = mSum.add(term);
    return term;
  }
}
