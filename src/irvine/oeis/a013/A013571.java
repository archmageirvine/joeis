package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013571 Expansion of e.g.f. exp(arctan(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013571 extends EgfSequence {

  /** Construct the sequence. */
  public A013571() {
    super(0, "exp((atan(x)/exp(x)))");
  }
}
