package irvine.oeis.a399;

import irvine.oeis.gf.EgfSequence;

/**
 * A399948 Expansion of e.g.f. 1/(1 + log(1 - x) * sinh(x)).
 * @author Gregory Morse
 */
public class A399948 extends EgfSequence {

  /** Construct the sequence. */
  public A399948() {
    super(0, "(1/(1 + (log((1 - x))*sinh(x))))");
  }
}
