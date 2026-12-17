package irvine.oeis.a101;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A101927 E.g.f. of sin(arcsinh(x)) (odd powers only).
 * @author Georg Fischer
 */
public class A101927 extends Sequence1 {

  private long mN = 1;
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
