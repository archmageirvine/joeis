package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330535 Expansion of e.g.f. Product_{k&gt;=1} 1 / (1 - arcsinh(x^k)).
 * @author Gregory Morse
 */
public class A330535 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330535() {
    super(1, "1/(1-asinh(x))");
  }
}
