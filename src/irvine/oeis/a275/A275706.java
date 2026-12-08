package irvine.oeis.a275;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A275706 a(n) = Re([n]_{1+i}!), where [n]_q! is the q-factorial, i = sqrt(-1).
 * @author Gregory Morse
 */
public class A275706 extends LambdaSequence {

  /** Construct the sequence. */
  public A275706() {
    super(0, n -> QFactorialPolynomials.gaussian(n).re());
  }
}
