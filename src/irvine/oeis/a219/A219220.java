package irvine.oeis.a219;

import irvine.oeis.a218.A218102;

/**
 * A219220 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} (n+1)^(n-1) * (n*x)^n * A(n*x)^(2*n)/n! * exp(-(n+1)*n*x*A(n*x)^2).
 * @author Gregory Morse
 */
public class A219220 extends A218102 {

  /** Construct the sequence. */
  public A219220() {
    super(1, 2);
  }
}
