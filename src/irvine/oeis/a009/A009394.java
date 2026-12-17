package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009394 Expansion of e.g.f.: log(1+tanh(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009394 extends EgfSequence {

  /** Construct the sequence. */
  public A009394() {
    super(0, "log(1+(tanh(x)*cos(x)))");
  }
}
