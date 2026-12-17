package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012660 Expansion of e.g.f. arctan(tanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012660 extends EgfSequence {

  /** Construct the sequence. */
  public A012660() {
    super(0, "atan((tanh(x)*exp(x)))");
  }
}
