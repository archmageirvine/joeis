package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012280 Expansion of e.g.f.: sech(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012280 extends EgfSequence {

  /** Construct the sequence. */
  public A012280() {
    super(0, "sech((exp(x)*log(1+x)))");
  }
}
