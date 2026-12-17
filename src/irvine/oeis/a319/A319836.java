package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319836 O.g.f. A(x) satisfies: [x^n] 1/(1-x)^(n^3) / exp( n^2*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319836 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319836() {
    super(n -> n.square(), (n, k) -> n.pow(3));
  }
}
