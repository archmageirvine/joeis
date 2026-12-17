package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012302 Expansion of e.g.f. sec(sin(x)*sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A012302 extends EgfSequence {

  /** Construct the sequence. */
  public A012302() {
    super(0, 2, "sec((sin(x)^2))");
  }
}
