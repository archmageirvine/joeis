package irvine.oeis.a331;

import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.a316.A316841;

/**
 * A331257 Numerator of squared radius of inscribed circle of the n-th triangle with integer sides in the list given by A316841. Denominators are A331258.
 * @author Gregory Morse
 */
public class A331257 extends A316841 {

  @Override
  public Z next() {
    advance();
    final long s = mI + mJ + mK;
    return new Q(Z.valueOf(s - 2 * mI).multiply(s - 2 * mJ).multiply(s - 2 * mK), 4 * s).num();
  }
}
