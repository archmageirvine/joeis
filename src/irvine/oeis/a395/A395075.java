package irvine.oeis.a395;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A395075 G.f. A(x) satisfies [x^n] exp( -n*A(x) ) / (1-n^3*x)^(1/n^2) = 0, for n &gt;= 1.
 * @author Gregory Morse
 */
public class A395075 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A395075() {
    super(n -> n, (n, k) -> n.pow(3 * k - 2));
  }
}
