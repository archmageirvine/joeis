package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009258 Expansion of exp(tanh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009258 extends EgfSequence {

  /** Construct the sequence. */
  public A009258() {
    super(0, "exp(tanh(sin(x)))");
  }
}
