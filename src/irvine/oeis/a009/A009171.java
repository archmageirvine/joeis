package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009171 Expansion of cosh(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009171 extends EgfSequence {

  /** Construct the sequence. */
  public A009171() {
    super(0, "cosh(tanh(x)*exp(x))");
  }
}
