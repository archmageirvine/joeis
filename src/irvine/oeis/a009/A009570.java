package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009570 Expansion of e.g.f. sinh(log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009570 extends EgfSequence {

  /** Construct the sequence. */
  public A009570() {
    super(0, "sinh(log(1+tanh(x)))");
  }
}
