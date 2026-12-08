package irvine.oeis.a274;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A274983 a(n) = [n]_phi! + [n]_{1-phi}!, where [n]_q! is the q-factorial, phi = (1+sqrt(5))/2.
 * @author Gregory Morse
 */
public class A274983 extends LambdaSequence {

  /** Construct the sequence. */
  public A274983() {
    super(0, n -> QFactorialPolynomials.golden(n, true));
  }
}
