package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256654 Least Fibonacci number not less than n.
 * @author Gregory Morse
 */
public class A256654 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ZERO;
  private Z mB = Z.ONE;

  @Override
  public Z next() {
    final Z x = Z.valueOf(++mN);
    while (mB.compareTo(x) < 0) {
      final Z t = mA.add(mB);
      mA = mB;
      mB = t;
    }
    return mB;
  }
}
