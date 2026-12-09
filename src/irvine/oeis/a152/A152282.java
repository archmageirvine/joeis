package irvine.oeis.a152;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A152282 Coefficients in a q-analog of the LambertW function at q=2: A(x) = Sum_{n&gt;=0} a(n)*x^n/faq(n,2) where faq(n,q) = q-factorial of n.
 * faq(n,q) = q-factorial of n.
 * @author Gregory Morse
 */
public class A152282 extends LambdaSequence {

  /** Construct the sequence. */
  public A152282() {
    super(0, n -> QFactorialPolynomials.lambert(n, 2));
  }
}
