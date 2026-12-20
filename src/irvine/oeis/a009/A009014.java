package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009014 Expansion of E.g.f.: (1 + x)/(1 + x + x^2/2).
 * @author Sean A. Irvine
 */
public class A009014 extends EgfSequence {

  /** Construct the sequence. */
  public A009014() {
    super(0, "(1+x)/(1+x+x^2/2)");
  }
}
