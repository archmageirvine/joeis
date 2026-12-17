package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009063 Expansion of e.g.f. cos(sinh(x)*sin(x)) in powers of x^4.
 * @author Sean A. Irvine
 */
public class A009063 extends EgfSequence {

  /** Construct the sequence. */
  public A009063() {
    super(0, 4, "cos((sinh(x)*sin(x)))");
  }
}
