package irvine.oeis.a395;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A395106 G.f. A(x) satisfies [x^n] exp( n*A(x) ) * (1-n^2*x)^(1/n) = 0, for n &gt;= 1.
 * @author Gregory Morse
 */
public class A395106 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A395106() {
    super(n -> n.negate(), (n, k) -> n.pow(2 * k - 1).negate());
  }
}
