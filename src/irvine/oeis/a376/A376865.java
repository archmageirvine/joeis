package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a372.A372368;

/**
 * A376865 a(1) = 1. Thereafter, if A007947(a(n-1)) is in A002110, a(n) = smallest prime not already a term (condition [A]). Otherwise, if q is the greatest prime &lt; Gpf(a(n-1)) which does not divide a(n-1), a(n) is the least novel multiple of q,(condition [B]).
 * @author Gregory Morse
 */
public class A376865 extends A372368 {

  @Override
  protected Z factor(final Z n, final Z greatest, final Z missing) {
    Z p = greatest;
    do {
      p = Functions.PREV_PRIME.z(p);
    } while (n.mod(p).isZero());
    return p;
  }
}
