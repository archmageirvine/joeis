package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012269 Expansion of e.g.f.: arctan(log(x+1)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012269 extends EgfSequence {

  /** Construct the sequence. */
  public A012269() {
    super(0, "atan((log(1+x)^2))");
  }
}
