package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012299 Expansion of e.g.f. arcsinh(sin(x)*sin(x)), even-indexed terms only.
 * @author Sean A. Irvine
 */
public class A012299 extends EgfSequence {

  /** Construct the sequence. */
  public A012299() {
    super(0, 2, "asinh((sin(x)^2))");
  }
}
