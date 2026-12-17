package irvine.oeis.a351;

import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A351626 a(1) = 1, a(2) = 2, a(3) = 4; for n &gt; 3, a(n) is the smallest positive number that has not appeared that shares a factor with both the largest and second largest value of all previous terms.
 * @author Gregory Morse
 */
public class A351626 extends GreedySharedFactors {

  private Z mMax = Z.TWO;
  private Z mSecond = Z.ONE;

  /** Construct the sequence. */
  public A351626() {
    super(1, 2, 4);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    if (y.compareTo(mMax) > 0) {
      mSecond = mMax;
      mMax = y;
    } else {
      mSecond = mSecond.max(y);
    }
    return new Z[] {mMax, mSecond};
  }
}
