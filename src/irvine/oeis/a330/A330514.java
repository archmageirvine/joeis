package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330514 Expansion of e.g.f. Product_{k&gt;=1} 1 / (1 - sin(x^k)).
 * @author Gregory Morse
 */
public class A330514 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330514() {
    super(1, "1/(1-sin(x))");
  }
}
