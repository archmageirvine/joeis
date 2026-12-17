package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319835 O.g.f. A(x) satisfies: [x^n] 1/(1-x)^(n^3) / exp( n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319835 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319835() {
    super(n -> n, (n, k) -> n.pow(3));
  }
}
