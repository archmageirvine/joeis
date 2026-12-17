package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009156 Expansion of e.g.f.: cosh(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009156 extends EgfSequence {

  /** Construct the sequence. */
  public A009156() {
    super(0, "cosh(tan(log(1+x)))");
  }
}
