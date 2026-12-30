package irvine.oeis.a219;

import irvine.oeis.a218.A218102;

/**
 * A219345 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} 3*(n+3)^(n-1) * (n*x)^n * A(n*x)^n/n! * exp(-(n+3)*n*x*A(n*x)).
 * @author Gregory Morse
 */
public class A219345 extends A218102 {

  /** Construct the sequence. */
  public A219345() {
    super(3, 1);
  }
}
