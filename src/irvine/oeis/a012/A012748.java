package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012748 Expansion of e.g.f. sec(arctanh(x)*cos(x)), only even powers.
 * @author Sean A. Irvine
 */
public class A012748 extends EgfSequence {

  /** Construct the sequence. */
  public A012748() {
    super(0, 2, "sec((atanh(x)*cos(x)))");
  }
}
