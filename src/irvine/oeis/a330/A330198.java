package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330198 Expansion of e.g.f. Product_{k&gt;=1} 1 / (2 - exp(x^k)).
 * @author Gregory Morse
 */
public class A330198 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330198() {
    super(1, "1/(2-exp(x))");
  }
}
