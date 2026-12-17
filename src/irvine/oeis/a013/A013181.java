package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013181 Expansion of e.g.f.: log(arctanh(x)+cos(x)) = x-2/2!*x^2+7/3!*x^3-28/4!*x^4+193/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013181 extends EgfSequence {

  /** Construct the sequence. */
  public A013181() {
    super(0, "log((atanh(x)+cos(x)))");
  }
}
