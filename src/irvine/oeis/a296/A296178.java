package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A296178 G.f. A(x) satisfies: [x^n] A(x)^(2^n) = 2^(n^2+n) for n&gt;=0.
 * @author Gregory Morse
 */
public class A296178 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A296178() {
    super(false, 2, n -> Z.TWO.pow(n), n -> Z.TWO.pow(n.square().add(n)), n -> Z.ZERO);
  }
}
