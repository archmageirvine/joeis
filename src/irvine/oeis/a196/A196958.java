package irvine.oeis.a196;

import irvine.oeis.a195.A195947;

/**
 * A196958 E.g.f. satisfies: A(x) = Sum_{n&gt;=0} 1/n! * Sum_{k=0..n} (-1)^(n-k) * C(n,k) * (1 + x/A(x)^k)^k.
 * @author Gregory Morse
 */
public class A196958 extends A195947 {

  /** Construct the sequence. */
  public A196958() {
    super(-1);
  }
}
