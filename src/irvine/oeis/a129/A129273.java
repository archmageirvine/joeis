package irvine.oeis.a129;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A129273 G.f.: 1-q = Sum_{k&gt;=0} a(k)*q^k * Faq(k+1,q)^2, where Faq(n,q) is the q-factorial of n.
 * @author Gregory Morse
 */
public class A129273 extends LambdaSequence {

  /** Construct the sequence. */
  public A129273() {
    super(0, new QFactorialPolynomials(2)::basis);
  }
}
