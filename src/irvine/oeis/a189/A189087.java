package irvine.oeis.a189;

import irvine.oeis.gf.EgfSequence;

/**
 * A189087 E.g.f.: sinh(x)/(1-sinh(x)-sinh(x)^2).
 *
 * E.g.f.: sinh(x)/(1-sinh(x)-sinh(x)^2)
 * @author Georg Fischer
 */
public class A189087 extends EgfSequence {

  /** Construct the sequence. */
  public A189087() {
    super(1, "sinh(x)/((1-sinh(x))-(sinh(x)^2))");
  }
}
