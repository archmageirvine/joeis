package irvine.oeis.a196;

import irvine.oeis.gf.ImplicitProductSequence;

/**
 * A196191 G.f. satisfies A(x) = 1/Product_{n&gt;=1} (1 - x^n/A(x^n)).
 * @author Gregory Morse
 */
public class A196191 extends ImplicitProductSequence {

  /** Construct the sequence. */
  public A196191() {
    super(0, false, k -> -1, k -> -1, k -> -k);
  }
}
