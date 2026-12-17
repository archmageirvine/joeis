package irvine.oeis.a360;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A360236 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(n+4))^(n+1) for n &gt;= 0.
 * @author Gregory Morse
 */
public class A360236 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A360236() {
    super(1, 4);
  }
}
