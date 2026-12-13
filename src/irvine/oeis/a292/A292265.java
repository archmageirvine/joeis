package irvine.oeis.a292;

import irvine.math.OddResidueOrbit;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a019.A019565;

/**
 * A292265 A multiplicative encoding (compressed) for the exponents of 2 obtained when using Shevelev's algorithm for computing A002326.
 * @author Gregory Morse
 */
public class A292265 extends Sequence0 {

  private final A019565 mEncoding = new A019565();
  private long mN = -1;

  @Override
  public Z next() {
    final OddResidueOrbit orbit = new OddResidueOrbit(++mN);
    Z result = Z.ONE;
    do {
      result = result.multiply(mEncoding.a(orbit.advance()));
    } while (orbit.value() != 1);
    return result;
  }
}
