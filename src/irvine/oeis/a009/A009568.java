package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009568 Expansion of e.g.f.: sinh(log(1+sinh(x))).
 * @author Sean A. Irvine
 */
public class A009568 extends EgfSequence {

  /** Construct the sequence. */
  public A009568() {
    super(0, "sinh(log(1+sinh(x)))");
  }
}
