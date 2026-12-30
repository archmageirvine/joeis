package irvine.oeis.a219;

import irvine.oeis.a218.A218102;

/**
 * A219344 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} 2*(n+2)^(n-1) * (n*x)^n * A(n*x)^n/n! * exp(-(n+2)*n*x*A(n*x)).
 * @author Gregory Morse
 */
public class A219344 extends A218102 {

  /** Construct the sequence. */
  public A219344() {
    super(2, 1);
  }
}
