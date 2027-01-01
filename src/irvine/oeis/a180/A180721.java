package irvine.oeis.a180;

import irvine.oeis.a179.A179326;

/**
 * A180721 L.g.f: A(x) = Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} E( a(n)*x )^n*x^n/n where E(x) = exp(A(x)) is the g.f. of A180720.
 * @author Gregory Morse
 */
public class A180721 extends A179326 {

  /** Construct the sequence. */
  public A180721() {
    super(0, new A180720());
  }
}
