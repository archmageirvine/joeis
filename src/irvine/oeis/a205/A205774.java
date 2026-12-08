package irvine.oeis.a205;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A205774 G.f. satisfies: A(x) = 1/Product_{n&gt;=1} (1 - x^n*A(x^n)^3).
 * @author Gregory Morse
 */
public class A205774 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A205774() {
    super(0, false, k -> 3, k -> -1, k -> -k);
  }
}
