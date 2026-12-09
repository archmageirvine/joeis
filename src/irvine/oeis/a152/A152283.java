package irvine.oeis.a152;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A152283 Coefficients in a q-analog of the LambertW function at q=3: A(x) = Sum_{n&gt;=0} a(n)*x^n/faq(n,3) where faq(n,q) = q-factorial of n.
 * faq(n,q) = q-factorial of n.
 * @author Gregory Morse
 */
public class A152283 extends LambdaSequence {

  /** Construct the sequence. */
  public A152283() {
    super(0, n -> QFactorialPolynomials.lambert(n, 3));
  }
}
