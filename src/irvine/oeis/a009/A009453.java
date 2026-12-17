package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009453 Expansion of e.g.f. sin(log(1 + tanh(x))).
 * @author Sean A. Irvine
 */
public class A009453 extends EgfSequence {

  /** Construct the sequence. */
  public A009453() {
    super(0, "sin(log(1+tanh(x)))");
  }
}
