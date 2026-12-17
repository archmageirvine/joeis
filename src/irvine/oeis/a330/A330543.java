package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330543 Expansion of e.g.f. Product_{k&gt;=1} (1 + arctan(x^k)).
 * @author Gregory Morse
 */
public class A330543 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330543() {
    super(1, "(1+atan(x))");
  }
}
