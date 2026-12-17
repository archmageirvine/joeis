package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009804 Expansion of tanh(sinh(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009804 extends EgfSequence {

  /** Construct the sequence. */
  public A009804() {
    super(0, "tanh((sinh(x)*exp(x)))");
  }
}
