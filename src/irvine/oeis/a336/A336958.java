package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336958 E.g.f.: 1 / (exp(2*x) - x).
 *
 * E.g.f.: 1 / (exp(2*x) - x)
 * @author Georg Fischer
 */
public class A336958 extends EgfSequence {

  /** Construct the sequence. */
  public A336958() {
    super(0, "1/(exp((2*x))-x)");
  }
}
