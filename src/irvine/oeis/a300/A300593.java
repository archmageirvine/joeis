package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300593 O.g.f. A(x) satisfies [x^n] exp( n^2 * A(x) ) = n^3 * [x^(n-1)] exp( n^2 * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300593 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300593() {
    super(n -> n.square().negate(), (n, k) -> n.pow(3 * k).negate());
  }
}
