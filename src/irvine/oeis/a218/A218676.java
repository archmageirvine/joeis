package irvine.oeis.a218;

import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A218676 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n*A(n*x)^(5*n)/n! * exp(-n*x*A(n*x)^5).
 * @author Gregory Morse
 */
public class A218676 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A218676() {
    super(5);
  }
}
