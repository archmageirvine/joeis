package irvine.oeis.a395;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A395024 G.f. A(x) satisfies [x^n] exp( -n*A(x) ) / (1-n^2*x)^n = 0, for n &gt;= 1.
 * @author Gregory Morse
 */
public class A395024 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A395024() {
    super(n -> n, (n, k) -> n.pow(2 * k + 1));
  }
}
