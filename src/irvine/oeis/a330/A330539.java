package irvine.oeis.a330;

import irvine.oeis.gf.EgfProductSequence;

/**
 * A330539 Expansion of e.g.f. Product_{k&gt;=1} (1 + arcsin(x^k)).
 * @author Gregory Morse
 */
public class A330539 extends EgfProductSequence {

  /** Construct the sequence. */
  public A330539() {
    super(1, "(1+asin(x))");
  }
}
