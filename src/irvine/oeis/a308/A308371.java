package irvine.oeis.a308;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A308371 G.f. A(x) satisfies: A(x) = x * Product_{k&gt;=1} 1/(1 - k*A(x^k)).
 * @author Gregory Morse
 */
public class A308371 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A308371() {
    super(1, false, k -> 1, k -> -k, k -> -k);
  }
}
