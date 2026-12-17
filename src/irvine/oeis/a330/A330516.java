package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330516 Expansion of e.g.f. Product_{k&gt;=1} sec(x^k) (even powers only).
 * @author Gregory Morse
 */
public class A330516 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330516() {
    super(2, "sec(x)");
  }
}
