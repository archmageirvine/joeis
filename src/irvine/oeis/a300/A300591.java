package irvine.oeis.a300;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A300591 O.g.f. A(x) satisfies [x^n] exp( n^2 * A(x) ) = n^2 * [x^(n-1)] exp( n^2 * A(x) ) for n &gt;= 1.
 * @author Gregory Morse
 */
public class A300591 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A300591() {
    super(n -> n.square().negate(), (n, k) -> n.pow(2 * k).negate());
  }
}
