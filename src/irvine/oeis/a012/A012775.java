package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012775 E.g.f.: arctan(sec(x)*log(x+1)) = x - 1/2!*x^2 + 3/3!*x^3 - 37/5!*x^5 + 345/6!*x^6 - ...
 * @author Sean A. Irvine
 */
public class A012775 extends EgfSequence {

  /** Construct the sequence. */
  public A012775() {
    super(0, "atan((sec(x)*log(1+x)))");
  }
}
