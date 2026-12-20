package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009024 Expansion of e.g.f.: x*cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009024 extends EgfSequence {

  /** Construct the sequence. */
  public A009024() {
    super(0, "x*cos(log(1+x))");
  }
}
