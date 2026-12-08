package irvine.oeis.a308;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A308370 G.f. A(x) satisfies: A(x) = x * Product_{k&gt;=1} (1 + A(x^k))^k.
 * @author Gregory Morse
 */
public class A308370 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A308370() {
    super(1, false, k -> 1, k -> 1, k -> (long) k * k);
  }
}
