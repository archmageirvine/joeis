package irvine.oeis.a112;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A112365 Least multiple of n such that every partial sum is a Fibonacci number.
 * @author Gregory Morse
 */
public class A112365 extends Sequence1 {

  private long mN = 0;
  private Z mSum = Z.ZERO;
  private int mIndex = 1;

  @Override
  public Z next() {
    ++mN;
    Z t;
    do {
      ++mIndex;
      t = Functions.FIBONACCI.z(mIndex).subtract(mSum);
    } while (t.mod(mN) != 0);
    mSum = mSum.add(t);
    return t;
  }
}
