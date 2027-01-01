package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A145190 Numbers k such that phi(1)*phi(2)*...*phi(k) / k is an integer, where phi(k) is the totient function (A000010).
 * @author Gregory Morse
 */
public class A145190 extends Sequence1 {

  private Z mProd = Z.ONE;
  private long mN = 0;

  @Override
  public Z next() {
    do {
      mProd = mProd.multiply(Functions.PHI.z(++mN));
    } while (mProd.mod(mN) != 0);
    return Z.valueOf(mN);
  }
}
