package irvine.oeis.a317;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A317342 O.g.f. A(x) satisfies: [x^n] 1/(1-x)^(n^2) / exp( n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A317342 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A317342() {
    super(n -> n, (n, k) -> n.square());
  }
}
