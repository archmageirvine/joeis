package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009270 Expansion of exp(tanh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009270 extends EgfSequence {

  /** Construct the sequence. */
  public A009270() {
    super(0, 2, "exp((tanh(x)*sin(x)))");
  }
}
