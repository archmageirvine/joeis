package irvine.oeis.a205;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A205777 G.f. satisfies: A(x) = 1/Product_{n&gt;=1} (1 - x^n/A(x^n)^n).
 * @author Gregory Morse
 */
public class A205777 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A205777() {
    super(0, false, k -> -k, k -> -1, k -> -k);
  }
}
