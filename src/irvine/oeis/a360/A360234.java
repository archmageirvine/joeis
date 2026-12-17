package irvine.oeis.a360;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A360234 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(n+2))^(n+1) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A360234 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A360234() {
    super(1, 2);
  }
}
