package irvine.oeis.a094;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A094302 a(1) = 1; if n &gt; a(n-1) then a(n) = n*a(n-1) else a(n) = least integer multiple of a(n-1)/n.
 * @author Gregory Morse
 */
public class A094302 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    final Z n = Z.valueOf(++mN);
    mA = n.compareTo(mA) > 0 ? mA.multiply(n) : mA.divide(mA.gcd(n));
    return mA;
  }
}
