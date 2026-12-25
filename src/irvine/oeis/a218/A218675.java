package irvine.oeis.a218;

import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A218675 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n*A(n*x)^(4*n)/n! * exp(-n*x*A(n*x)^4).
 * @author Gregory Morse
 */
public class A218675 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A218675() {
    super(4);
  }
}
