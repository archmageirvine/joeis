package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009640 Expansion of e.g.f.: tan(log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009640 extends EgfSequence {

  /** Construct the sequence. */
  public A009640() {
    super(0, "tan(log(1+tanh(x)))");
  }
}
