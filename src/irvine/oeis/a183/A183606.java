package irvine.oeis.a183;

import irvine.math.z.Z;
import irvine.oeis.gf.DiagonalPowerSequence;

/**
 * A183606 G.f. satisfies: [x^(n+1)] A(x)^n = n*(n+1)*{[x^n] A(x)^n} for n&gt;=0.
 * @author Gregory Morse
 */
public class A183606 extends DiagonalPowerSequence {

  /** Construct the sequence. */
  public A183606() {
    super(false, 1, n -> n.subtract(1), n -> Z.ZERO, n -> n.multiply(n.subtract(1)));
  }
}
