package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330518 Expansion of e.g.f. Product_{k&gt;=1} (sec(x^k) + tan(x^k)).
 * @author Gregory Morse
 */
public class A330518 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330518() {
    super(1, "(sec(x)+tan(x))");
  }
}
