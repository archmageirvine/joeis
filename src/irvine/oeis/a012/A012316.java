package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012316 Expansion of e.g.f.: exp(arcsin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A012316 extends EgfSequence {

  /** Construct the sequence. */
  public A012316() {
    super(0, "exp((asin(x)*exp(x)))");
  }
}
