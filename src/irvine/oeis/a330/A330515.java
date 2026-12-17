package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330515 Expansion of e.g.f. Product_{k&gt;=1} 1 / (1 - sinh(x^k)).
 * @author Gregory Morse
 */
public class A330515 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330515() {
    super(1, "1/(1-sinh(x))");
  }
}
