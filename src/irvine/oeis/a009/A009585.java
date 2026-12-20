package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009585 E.g.f. sinh(log(1+x)^2).
 * @author Sean A. Irvine
 */
public class A009585 extends EgfSequence {

  /** Construct the sequence. */
  public A009585() {
    super(0, "sinh(log(1+x)^2)");
  }
}
