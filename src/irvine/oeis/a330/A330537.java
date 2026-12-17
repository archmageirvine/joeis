package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330537 Expansion of e.g.f. Product_{k&gt;=1} 1 / (1 - arctan(x^k)).
 * @author Gregory Morse
 */
public class A330537 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330537() {
    super(1, "1/(1-atan(x))");
  }
}
