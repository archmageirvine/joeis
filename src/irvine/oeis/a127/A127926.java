package irvine.oeis.a127;

import irvine.oeis.LambdaSequence;
import irvine.oeis.QFactorialPolynomials;

/**
 * A127926 G.f.: 1-q = Sum_{k&gt;=0} a(k)*q^k*Faq(k+1,q), where Faq(n,q) is the q-factorial of n.
 * @author Gregory Morse
 */
public class A127926 extends LambdaSequence {

  /** Construct the sequence. */
  public A127926() {
    super(0, new QFactorialPolynomials(1)::basis);
  }
}
