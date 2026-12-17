package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300615 O.g.f. A(x) satisfies: [x^n] exp( n^5 * A(x) ) = n^5 * [x^(n-1)] exp( n^5 * A(x) ) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300615 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300615() {
    super(n -> n.pow(5).negate(), (n, k) -> n.pow(5 * k).negate());
  }
}
