package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A134046 G.f. A(x) satisfies: [x^n] A(x)^(2^n) = 4^n for n&gt;=0.
 * @author Gregory Morse
 */
public class A134046 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A134046() {
    super(false, 2, n -> Z.TWO.pow(n), n -> Z.FOUR.pow(n), n -> Z.ZERO);
  }
}
