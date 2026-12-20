package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009493 Expansion of sin(sinh(x))*x.
 * @author Sean A. Irvine
 */
public class A009493 extends EgfSequence {

  /** Construct the sequence. */
  public A009493() {
    super(0, 2, "sin(sinh(x))*x");
  }
}
