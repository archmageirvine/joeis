package irvine.oeis.a336;

import irvine.oeis.gf.EgfSequence;

/**
 * A336951 E.g.f.: 1 / (1 - x * exp(3*x)).
 *
 * E.g.f.: 1 / (1 - x * exp(3*x))
 * @author Georg Fischer
 */
public class A336951 extends EgfSequence {

  /** Construct the sequence. */
  public A336951() {
    super(0, "1/(1-(x*exp((3*x))))");
  }
}
