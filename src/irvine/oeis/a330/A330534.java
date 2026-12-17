package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330534 Expansion of e.g.f. Product_{k&gt;=1} 1 / (1 - arcsin(x^k)).
 * @author Gregory Morse
 */
public class A330534 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330534() {
    super(1, "1/(1-asin(x))");
  }
}
