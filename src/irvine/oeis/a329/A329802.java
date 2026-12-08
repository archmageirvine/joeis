package irvine.oeis.a329;

import irvine.oeis.gf.DilatedProductSequence;

/**
 * A329802 G.f. A(x) satisfies: A(x) = 1 / (1 - x * Product_{k&gt;=1} A(x^k)).
 * @author Gregory Morse
 */
public class A329802 extends DilatedProductSequence {

  /** Construct the sequence. */
  public A329802() {
    super(true);
  }
}
