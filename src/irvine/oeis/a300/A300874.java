package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300874 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1) * A(x) ) = 2*n * [x^(n-1)] exp( n*(n+1) * A(x) ) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300874 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300874() {
    super(n -> n.multiply(n.add(1)).negate(), (n, k) -> n.multiply2().pow(k).negate());
  }
}
