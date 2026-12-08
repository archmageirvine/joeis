package irvine.oeis.a205;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A205773 G.f. satisfies: A(x) = 1/Product_{n&gt;=1} (1 - 3*x^n*A(x^n)).
 * @author Gregory Morse
 */
public class A205773 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A205773() {
    super(0, false, k -> 1, k -> -3, k -> -k);
  }
}
