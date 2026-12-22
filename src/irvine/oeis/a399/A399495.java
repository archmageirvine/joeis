package irvine.oeis.a399;

import irvine.oeis.gf.EgfSequence;

/**
 * A399495 Expansion of e.g.f. 1/(1 - log(1 - x) * (exp(-x) - 1)).
 * @author Gregory Morse
 */
public class A399495 extends EgfSequence {

  /** Construct the sequence. */
  public A399495() {
    super(0, "(1/(1 - (log((1 - x))*(exp((0 - x)) - 1))))");
  }
}
