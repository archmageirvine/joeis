package irvine.oeis.a152;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A152284 E.g.f.: A(x) = Sum_{n&gt;=0} x^n*faq(n,x)/n!, where faq(n,q) = q-factorial of n.
 * @author Gregory Morse
 */
public class A152284 extends LambdaSequence {

  /** Construct the sequence. */
  public A152284() {
    super(0, QFactorialPolynomials::exponential);
  }
}
