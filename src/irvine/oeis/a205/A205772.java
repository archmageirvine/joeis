package irvine.oeis.a205;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A205772 G.f. satisfies: A(x) = 1/Product_{n&gt;=1} (1 - 2*x^n*A(x^n)).
 * @author Gregory Morse
 */
public class A205772 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A205772() {
    super(0, false, k -> 1, k -> -2, k -> -k);
  }
}
