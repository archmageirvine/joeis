package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300871 O.g.f. A(x) satisfies: [x^n] exp( n*(n+1) * A(x) ) = n*(n+1) * [x^(n-1)] exp( n*(n+1) * A(x) ) for n&gt;=1.
 * @author Gregory Morse
 */
public class A300871 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300871() {
    super(n -> n.multiply(n.add(1)).negate(), (n, k) -> n.multiply(n.add(1)).pow(k).negate());
  }
}
