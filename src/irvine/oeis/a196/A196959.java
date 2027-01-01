package irvine.oeis.a196;

import irvine.oeis.a195.A195947;

/**
 * A196959 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} 1/n! * Sum_{k=0..n} (-1)^(n-k) * C(n,k) * (1 + x*A(x)^(2*k))^k.
 * @author Gregory Morse
 */
public class A196959 extends A195947 {

  /** Construct the sequence. */
  public A196959() {
    super(2);
  }
}
