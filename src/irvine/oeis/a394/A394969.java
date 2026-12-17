package irvine.oeis.a394;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A394969 G.f. A(x) satisfies [x^n] exp( n*x/(1-n^2*x) - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A394969 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A394969() {
    super(n -> n, (n, k) -> n.pow(2 * k - 1).multiply(k));
  }
}
