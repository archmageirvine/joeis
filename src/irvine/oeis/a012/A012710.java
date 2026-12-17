package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012710 Expansion of e.g.f. sin(arctanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012710 extends EgfSequence {

  /** Construct the sequence. */
  public A012710() {
    super(0, "sin((atanh(x)*exp(x)))");
  }
}
