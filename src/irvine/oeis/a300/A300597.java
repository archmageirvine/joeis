package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300597 O.g.f. A(x) satisfies [x^n] exp( n^4 * A(x) ) = n^4 * [x^(n-1)] exp( n^4 * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300597 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300597() {
    super(n -> n.pow(4).negate(), (n, k) -> n.pow(4 * k).negate());
  }
}
