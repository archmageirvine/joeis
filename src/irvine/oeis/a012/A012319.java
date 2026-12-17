package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012319 Expansion of e.g.f. arctan(arcsin(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012319 extends EgfSequence {

  /** Construct the sequence. */
  public A012319() {
    super(0, "atan((asin(x)*exp(x)))");
  }
}
