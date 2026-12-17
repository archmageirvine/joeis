package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012659 Expansion of e.g.f. arcsin(tanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012659 extends EgfSequence {

  /** Construct the sequence. */
  public A012659() {
    super(0, "asin((tanh(x)*exp(x)))");
  }
}
