package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009614 Expansion of sinh(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009614 extends EgfSequence {

  /** Construct the sequence. */
  public A009614() {
    super(0, "sinh(tanh(log(1+x)))");
  }
}
