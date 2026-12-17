package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009218 Expansion of e.g.f. exp(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009218 extends EgfSequence {

  /** Construct the sequence. */
  public A009218() {
    super(0, "exp(sinh(log(1+x)))");
  }
}
