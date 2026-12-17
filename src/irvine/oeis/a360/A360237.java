package irvine.oeis.a360;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A360237 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(n+5))^(n+1) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A360237 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A360237() {
    super(1, 5);
  }
}
