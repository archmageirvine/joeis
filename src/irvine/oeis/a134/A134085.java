package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A134085 G.f. A(x) satisfies: [x^(n+1)] A(x)^(2^(n-1)) = [x^n] A(x)^(2^(n-1)) for n&gt;=0.
 * @author Gregory Morse
 */
public class A134085 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A134085() {
    super(false, 2, n -> Z.TWO.pow(n.subtract(2)), n -> Z.ZERO, n -> Z.ONE);
  }
}
