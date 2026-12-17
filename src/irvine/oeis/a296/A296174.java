package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A296174 E.g.f. A(x) satisfies: [x^(n-1)] A(x)^(n^4) = [x^n] A(x)^(n^4) for n&gt;=1.
 * @author Gregory Morse
 */
public class A296174 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A296174() {
    super(true, 1, n -> n.pow(4), n -> Z.ZERO, n -> Z.ONE);
  }
}
