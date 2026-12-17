package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368286 Expansion of e.g.f. exp(-x) / (1 + 2*log(1 - x)).
 * @author Georg Fischer
 */
public class A368286 extends EgfSequence {

  /** Construct the sequence. */
  public A368286() {
    super(0, "exp((0-x))/(1+(2*log((1-x))))");
  }
}
