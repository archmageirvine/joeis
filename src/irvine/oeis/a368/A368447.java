package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368447 Expansion of e.g.f. exp(-x) / (1 + log(1 - 3*x)).
 * @author Georg Fischer
 */
public class A368447 extends EgfSequence {

  /** Construct the sequence. */
  public A368447() {
    super(0, "exp((0-x))/(1+log((1-(3*x))))");
  }
}
