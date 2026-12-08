package irvine.oeis.a308;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A308368 G.f. A(x) satisfies: A(x) = x * Product_{k&gt;=1} (1 + A(x^k))/(1 - A(x^k)).
 * @author Gregory Morse
 */
public class A308368 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A308368() {
    super(1, false, k -> new Factor[] {new Factor(1, 1, k), new Factor(1, -1, -k)});
  }
}
