package irvine.oeis.a218;

import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A218674 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n*A(n*x)^(3*n)/n! * exp(-n*x*A(n*x)^3).
 * @author Gregory Morse
 */
public class A218674 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A218674() {
    super(3);
  }
}
