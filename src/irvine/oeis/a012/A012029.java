package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012029 E.g.f.: sech(sin(arctan(x))) (even powers only).
 * @author Sean A. Irvine
 */
public class A012029 extends EgfSequence {

  /** Construct the sequence. */
  public A012029() {
    super(0, 2, "sech(sin(atan(x)))");
  }
}
