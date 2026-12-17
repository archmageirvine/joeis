package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201368 E.g.f.: 4*exp(4*x) / (5 - exp(4*x)).
 * @author Georg Fischer
 */
public class A201368 extends EgfSequence {

  /** Construct the sequence. */
  public A201368() {
    super(0, "4*exp(4*x)/(5-exp(4*x))");
  }
}
