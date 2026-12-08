package irvine.oeis.a385;

import irvine.oeis.gf.DilatedProductSequence;

/**
 * A385635 G.f. satisfies A(x) = x + Product_{n&gt;=2} A(x^n) with A(0) = 1.
 * @author Gregory Morse
 */
public class A385635 extends DilatedProductSequence {

  /** Construct the sequence. */
  public A385635() {
    super(false);
  }
}
