package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009566 Expansion of e.g.f. sinh(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009566 extends EgfSequence {

  /** Construct the sequence. */
  public A009566() {
    super(0, "sinh(log(1+log(1+x)))");
  }
}
