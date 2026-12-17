package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012466 E.g.f. sec(arctan(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A012466 extends EgfSequence {

  /** Construct the sequence. */
  public A012466() {
    super(0, 2, "sec((atan(x)^2))");
  }
}
