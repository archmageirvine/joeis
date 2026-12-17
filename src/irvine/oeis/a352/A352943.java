package irvine.oeis.a352;

import irvine.math.z.Z;
import irvine.oeis.GreedySharedFactors;

/**
 * A352943 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number that has not appeared that shares a factor with the sum of the largest and second largest value of all previous terms.
 * @author Gregory Morse
 */
public class A352943 extends GreedySharedFactors {

  private Z mMax = Z.ONE;
  private Z mSecond = Z.ONE;

  /** Construct the sequence. */
  public A352943() {
    super(1, 2);
  }

  @Override
  protected Z[] targets(final Z x, final Z y) {
    if (y.compareTo(mMax) > 0) {
      mSecond = mMax;
      mMax = y;
    } else {
      mSecond = mSecond.max(y);
    }
    return new Z[] {mMax.add(mSecond)};
  }
}
