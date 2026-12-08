package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A192635 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n*A(x^n/(1-x^n))/n ).
 * @author Gregory Morse
 */
public class A192635 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A192635() {
    super(0, 1, 1, false, Substitution.GEOMETRIC, k -> Z.ONE);
  }
}
