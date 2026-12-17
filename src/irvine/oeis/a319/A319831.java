package irvine.oeis.a319;

import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A319831 O.g.f. A(x) satisfies: [x^n] (1+x)^(n^3) / exp( n*A(x) ) = 0  for n &gt;= 1.
 * @author Gregory Morse
 */
public class A319831 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A319831() {
    super(n -> n, (n, k) -> (k & 1) == 1 ? n.pow(3) : n.pow(3).negate());
  }
}
