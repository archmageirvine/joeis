package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013255 Expansion of e.g.f.: cosh(log(x+1)-arctan(x)).
 * @author Sean A. Irvine
 */
public class A013255 extends EgfSequence {

  /** Construct the sequence. */
  public A013255() {
    super(0, "cosh((log(1+x)-atan(x)))");
  }
}
