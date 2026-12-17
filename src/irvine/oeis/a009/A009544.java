package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009544 Expansion of sin(x)*exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009544 extends EgfSequence {

  /** Construct the sequence. */
  public A009544() {
    super(0, "exp(tanh(x))*sin(x)");
  }
}
