package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300617 O.g.f. A(x) satisfies [x^n] exp( n * A(x) ) = n^2 * [x^(n-1)] exp( n * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300617 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300617() {
    super(n -> n.negate(), (n, k) -> n.pow(2 * k).negate());
  }
}
