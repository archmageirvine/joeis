package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A101928 E.g.f. cos(arcsinh(x)) = sin(arccosh(x)) (even powers only).
 * @author Georg Fischer
 */
public class A101928 extends Sequence1 {

  private long mN = 0;
  private Z mA = Z.ONE;

  @Override
  public Z next() {
    // (1+x^2)y'' + xy' + y = 0.
    final Z t = mA;
    mA = mA.multiply(-mN * mN - 1);
    mN += 2;
    return t;
  }
}
