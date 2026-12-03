package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;
import irvine.oeis.Sequence0;

/**
 * A301872 Smallest integer k &gt;= 0 such that the maximum digit of k^2 written in factorial base equals n.
 * @author Gregory Morse
 */
public class A301872 extends Sequence0 {

  private long mN = -1;
  private Z mFactorial = Z.ONE;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    mFactorial = mFactorial.multiply(mN);
    // A digit n first becomes possible at n*n!. For n >= 4 the interval
    // [n*n!, (n+1)*n!) contains ceil(sqrt(n*n!))^2 since n! >= 4*n+2.
    Z k = Functions.CEIL_SQRT.z(mFactorial.multiply(mN));
    if (mN < 4) {
      final Z target = Z.valueOf(mN);
      while (!target.equals(ZUtils.factorialBaseList(k.square()).stream().max(Z::compareTo).orElse(Z.ZERO))) {
        k = k.add(1);
      }
    }
    return k;
  }
}
