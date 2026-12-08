package irvine.oeis.a308;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A308379 E.g.f. A(x) satisfies: A(x) = x * Product_{k&gt;=1} 1/(1 - A(x^k))^(1/k).
 * @author Gregory Morse
 */
public class A308379 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A308379() {
    super(1, true, k -> 1, k -> -1, k -> -1);
  }
}
