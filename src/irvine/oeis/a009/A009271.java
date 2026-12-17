package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009271 Expansion of exp(tanh(x)*sinh(x)).
 * @author Sean A. Irvine
 */
public class A009271 extends EgfSequence {

  /** Construct the sequence. */
  public A009271() {
    super(0, 2, "exp((tanh(x)*sinh(x)))");
  }
}
