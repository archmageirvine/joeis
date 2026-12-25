package irvine.oeis.a337;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a000.A000111;

/**
 * A337446 E.g.f.: exp(2*x) * (BesselI(0,2*x) - BesselI(1,2*x)) / (sec(x) + tan(x)).
 * @author Gregory Morse
 */
public class A337446 extends A000111 {

  @Override
  public Z next() {
    super.next();
    Z total = Z.ZERO;
    for (int k = 0; k <= mN; ++k) {
      final Z term = Binomial.binomial(mN, k).multiply(Functions.CATALAN.z(k)).multiply(mA.get(mN - k));
      total = ((mN - k) & 1) == 0 ? total.add(term) : total.subtract(term);
    }
    return total;
  }
}
