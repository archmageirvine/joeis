package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300619 O.g.f. A(x) satisfies [x^n] exp( n * A(x) ) = n^3 * [x^(n-1)] exp( n * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300619 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300619() {
    super(n -> n.negate(), (n, k) -> n.pow(3 * k).negate());
  }
}
