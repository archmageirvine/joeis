package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336948 Expansion of e.g.f. 1 / (exp(-3*x) - x).
 *
 * E.g.f.: 1 / (exp(-3*x) - x)
 * @author Georg Fischer
 */
public class A336948 extends EgfSequence {

  /** Construct the sequence. */
  public A336948() {
    super(0, "1/(exp((-(3*x)))-x)");
  }
}
