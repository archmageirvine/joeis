package irvine.oeis.a192;

import irvine.math.z.Z;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A192634 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n*A(x^n + x^(2*n))/n ).
 * @author Gregory Morse
 */
public class A192634 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A192634() {
    super(0, 1, 1, false, Substitution.QUADRATIC, k -> Z.ONE);
  }
}
