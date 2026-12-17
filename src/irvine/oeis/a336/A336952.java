package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336952 E.g.f.: 1 / (1 - x * exp(4*x)).
 *
 * E.g.f.: 1 / (1 - x * exp(4*x))
 * @author Georg Fischer
 */
public class A336952 extends EgfSequence {

  /** Construct the sequence. */
  public A336952() {
    super(0, "1/(1-(x*exp((4*x))))");
  }
}
