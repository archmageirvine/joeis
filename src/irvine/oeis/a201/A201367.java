package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201367 E.g.f.: 3*exp(3*x) / (5 - 2*exp(3*x)).
 * @author Georg Fischer
 */
public class A201367 extends EgfSequence {

  /** Construct the sequence. */
  public A201367() {
    super(0, "3*exp(3*x)/(5-2*exp(3*x))");
  }
}
