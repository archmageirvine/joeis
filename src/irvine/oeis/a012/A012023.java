package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012023 Expansion of e.g.f. cos(sin(arctan(x))) (even powers).
 * @author Sean A. Irvine
 */
public class A012023 extends EgfSequence {

  /** Construct the sequence. */
  public A012023() {
    super(0, 2, "cos(sin(atan(x)))");
  }
}
