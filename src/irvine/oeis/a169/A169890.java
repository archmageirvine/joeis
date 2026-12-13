package irvine.oeis.a169;

import irvine.math.z.Z;
import irvine.oeis.a004.A004514;

/**
 * A169890 Carryless sum 1+2+3+...+n.
 * @author Gregory Morse
 */
public class A169890 extends A004514 {

  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    mSum = nimSum(10, mSum, mN);
    return mSum;
  }
}
