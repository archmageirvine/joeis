package irvine.oeis.a360;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A360231 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(n-1))^(n+1) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A360231 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A360231() {
    super(1, -1);
  }
}
