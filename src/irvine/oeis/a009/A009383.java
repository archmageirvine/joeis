package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009383 Expansion of log(1+tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009383 extends EgfSequence {

  /** Construct the sequence. */
  public A009383() {
    super(0, "log(1+tanh(log(1+x)))");
  }
}
