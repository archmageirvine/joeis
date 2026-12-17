package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009814 Expansion of tanh(tan(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009814 extends EgfSequence {

  /** Construct the sequence. */
  public A009814() {
    super(0, "tanh((tan(x)*exp(x)))");
  }
}
