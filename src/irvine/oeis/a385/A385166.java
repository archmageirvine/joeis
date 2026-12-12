package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.math.zi.GaussianUnits;
import irvine.math.zi.Zi;
import irvine.oeis.a002.A002145;

/**
 * A385166 Let p = A002145(n) be the n-th prime == 3 (mod 4); a(n) = (p+1) * ord(5,p) / ord(2+-i,p) = (p+1) * ord(5,p) / A385165(n). Here ord(a,m) is the multiplicative order of a modulo m.
 * @author Gregory Morse
 */
public class A385166 extends A002145 {

  @Override
  public Z next() {
    final Z p = super.next();
    return p.add(1).multiply(GaussianUnits.order(new Zi(5), p)).divide(GaussianUnits.order(new Zi(2, 1), p));
  }
}
