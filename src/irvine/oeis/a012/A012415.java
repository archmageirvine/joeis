package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012415 Expansion of e.g.f. tanh(arctan(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012415 extends EgfSequence {

  /** Construct the sequence. */
  public A012415() {
    super(0, "tanh((atan(x)*exp(x)))");
  }
}
