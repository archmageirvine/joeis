package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330074 Expansion of e.g.f. Product_{k&gt;=1} (1 - log(1 - x^k)).
 * @author Gregory Morse
 */
public class A330074 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330074() {
    super(1, "(1-log(1-x))");
  }
}
