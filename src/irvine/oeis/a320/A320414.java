package irvine.oeis.a320;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A320414 O.g.f. A(x) satisfies [x^n] exp(-n*A(x)) / (1 - n^2*x) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A320414 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A320414() {
    super(n -> n, (n, k) -> n.pow(2 * k));
  }
}
