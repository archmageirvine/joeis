package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012301 Expansion of e.g.f. arctanh(sin(x)*sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A012301 extends EgfSequence {

  /** Construct the sequence. */
  public A012301() {
    super(0, 2, "atanh((sin(x)^2))");
  }
}
