package irvine.oeis.a394;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A394968 G.f. A(x) satisfies [x^n] exp( n*x/(1-n*x) - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A394968 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A394968() {
    super(n -> n, (n, k) -> n.pow(k).multiply(k));
  }
}
