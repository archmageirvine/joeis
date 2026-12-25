package irvine.oeis.a218;

import irvine.oeis.gf.ImplicitWeightedExponentialSum;

/**
 * A218673 O.g.f. satisfies: A(x) = Sum_{n&gt;=0} n^n * x^n*A(n*x)^(2*n)/n! * exp(-n*x*A(n*x)^2).
 * @author Gregory Morse
 */
public class A218673 extends ImplicitWeightedExponentialSum {

  /** Construct the sequence. */
  public A218673() {
    super(2);
  }
}
