package irvine.oeis.a302;

import irvine.oeis.gf.ImplicitBinomialPowers;

/**
 * A302702 G.f. A(x) satisfies: [x^n] A(x)^(n+1) = [x^n] (1 + x*A(x)^n)^(n+1) for n&gt;=0.
 * @author Gregory Morse
 */
public class A302702 extends ImplicitBinomialPowers {

  /** Construct the sequence. */
  public A302702() {
    super(1, 0);
  }
}
