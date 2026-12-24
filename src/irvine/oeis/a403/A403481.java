package irvine.oeis.a403;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A403481 a(n) = (2^n - 2)*(2^n - 1) + 1.
 * @author Sean A. Irvine
 */
public class A403481 extends Sequence0 {

  private long mN = -1;

  @Override
  public Z next() {
    final Z t = Z.ONE.shiftLeft(++mN);
    return t.subtract(2).multiply(t.subtract(1)).add(1);
  }
}
