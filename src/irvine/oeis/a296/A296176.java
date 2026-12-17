package irvine.oeis.a296;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A296176 E.g.f. A(x) satisfies: [x^(n-1)] A(x)^(n^5) = [x^n] A(x)^(n^5) for n&gt;=1.
 * @author Gregory Morse
 */
public class A296176 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A296176() {
    super(true, 1, n -> n.pow(5), n -> Z.ZERO, n -> Z.ONE);
  }
}
