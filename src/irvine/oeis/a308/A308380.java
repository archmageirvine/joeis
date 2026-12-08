package irvine.oeis.a308;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A308380 E.g.f. A(x) satisfies: A(x) = x * Product_{k&gt;=1} (1 + A(x^k))^(1/k).
 * @author Gregory Morse
 */
public class A308380 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A308380() {
    super(1, true, k -> 1, k -> 1, k -> 1);
  }
}
