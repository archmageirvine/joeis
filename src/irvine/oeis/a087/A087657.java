package irvine.oeis.a087;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * A087657 a(n) = abs(prime(n)-a(n-1)) + abs(prime(n)-a(n-2)) + abs(prime(n)-a(n-3)).
 * @author Sean A. Irvine
 */
public class A087657 extends A000040 {

  private Z mA = Z.ONE;
  private Z mB = Z.ONE;
  private Z mC = Z.ONE;

  @Override
  public Z next() {
    final Z p = super.next();
    if (p.compareTo(Z.THREE) <= 0) {
      return Z.ONE;
    }
    final Z t = p.subtract(mC).abs().add(p.subtract(mB).abs()).add(p.subtract(mA).abs());
    mA = mB;
    mB = mC;
    mC = t;
    return t;
  }
}

