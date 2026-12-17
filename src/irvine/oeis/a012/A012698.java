package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012698 E.g.f.: sin(arctanh(x)*log(x+1)) = 2/2!*x^2 - 3/3!*x^3 + 16/4!*x^4 - 50/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A012698 extends EgfSequence {

  /** Construct the sequence. */
  public A012698() {
    super(0, "sin((atanh(x)*log(1+x)))");
  }
}
