package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012661 Expansion of e.g.f. arcsinh(tanh(x) * exp(x)).
 * @author Sean A. Irvine
 */
public class A012661 extends EgfSequence {

  /** Construct the sequence. */
  public A012661() {
    super(0, "asinh((tanh(x)*exp(x)))");
  }
}
