package irvine.oeis.a298;

import irvine.oeis.gf.EgfSequence;

/**
 * A298374 Expansion of e.g.f. 1/(1 - x)^exp(-x).
 *
 * E.g.f.: 1/(1 - x)^exp(-x)
 * @author Georg Fischer
 */
public class A298374 extends EgfSequence {

  /** Construct the sequence. */
  public A298374() {
    super(0, "1/exp((log((1-x))*exp((-x))))");
  }
}
