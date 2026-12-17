package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201366 E.g.f.: 2*exp(2*x) / (5 - 3*exp(2*x)).
 * @author Georg Fischer
 */
public class A201366 extends EgfSequence {

  /** Construct the sequence. */
  public A201366() {
    super(0, "2*exp(2*x)/(5-3*exp(2*x))");
  }
}
