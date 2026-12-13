package irvine.oeis.a385;

import irvine.math.z.Z;
import irvine.math.zi.GaussianUnits;
import irvine.math.zi.Zi;
import irvine.oeis.a002.A002145;

/**
 * A385163 Let p = A002145(n) be the n-th prime == 3 (mod 4); a(n) is the multiplicative order of 1+-i modulo p in Gaussian integers.
 * @author Gregory Morse
 */
public class A385163 extends A002145 {

  @Override
  public Z next() {
    return GaussianUnits.order(new Zi(-4), super.next()).multiply(4);
  }
}
