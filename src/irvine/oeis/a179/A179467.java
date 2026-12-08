package irvine.oeis.a179;

import irvine.math.function.Functions;
import irvine.oeis.gf.DilatedExponentialSequence;

/**
 * A179467 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} sigma(n)*A(x^n)*x^n/n ).
 * @author Gregory Morse
 */
public class A179467 extends DilatedExponentialSequence {

  /** Construct the sequence. */
  public A179467() {
    super(0, 1, 1, false, Substitution.IDENTITY, Functions.SIGMA1::z);
  }
}
