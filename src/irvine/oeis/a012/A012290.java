package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012290 Expansion of e.g.f. arctan(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012290 extends EgfSequence {

  /** Construct the sequence. */
  public A012290() {
    super(0, "atan((sin(x)*exp(x)))");
  }
}
