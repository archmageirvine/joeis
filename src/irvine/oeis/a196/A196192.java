package irvine.oeis.a196;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A196192 G.f. satisfies A(x) = 1/Product_{n&gt;=1} (1 - x^n*A(x^n)^2).
 * @author Gregory Morse
 */
public class A196192 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A196192() {
    super(0, false, k -> 2, k -> -1, k -> -k);
  }
}
