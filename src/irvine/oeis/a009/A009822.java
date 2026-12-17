package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009822 Expansion of tanh(tanh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009822 extends EgfSequence {

  /** Construct the sequence. */
  public A009822() {
    super(0, "tanh((tanh(x)*exp(x)))");
  }
}
