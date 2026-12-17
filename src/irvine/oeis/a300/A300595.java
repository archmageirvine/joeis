package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300595 O.g.f. A(x) satisfies [x^n] exp( n^3 * A(x) ) = n^3 * [x^(n-1)] exp( n^3 * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300595 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300595() {
    super(n -> n.pow(3).negate(), (n, k) -> n.pow(3 * k).negate());
  }
}
