package irvine.oeis.a359;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A359803 a(1) = 1; for n &gt; 1, a(n) = n-1 if a(n-1) = 1, otherwise, apply the '3x+1' function to a(n-1).
 * @author Gregory Morse
 */
public class A359803 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    if (mN > 0) {
      mA = mA.isOne() ? Z.valueOf(mN) : Functions.COLLATZ.z(mA);
    }
    ++mN;
    return mA;
  }
}
