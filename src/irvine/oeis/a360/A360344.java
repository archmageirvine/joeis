package irvine.oeis.a360;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A360344 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(2*n))^(n+1) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A360344 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A360344() {
    super(2, 0);
  }
}
