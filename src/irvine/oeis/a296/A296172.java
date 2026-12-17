package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A296172 E.g.f. A(x) satisfies: [x^(n-1)] A(x)^(n^3) = [x^n] A(x)^(n^3) for n&gt;=1.
 * @author Gregory Morse
 */
public class A296172 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A296172() {
    super(true, 1, n -> n.pow(3), n -> Z.ZERO, n -> Z.ONE);
  }
}
