package irvine.oeis.a302;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A302703 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^(n+1))^(n+1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A302703 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A302703() {
    super(1, 1);
  }
}
