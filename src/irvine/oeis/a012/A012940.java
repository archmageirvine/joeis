package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012940 Expansion of e.g.f. cos(tan(x)+sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012940 extends EgfSequence {

  /** Construct the sequence. */
  public A012940() {
    super(0, 2, "cos((tan(x)+sin(x)))");
  }
}
