package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009387 Expansion of log(1+tanh(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009387 extends EgfSequence {

  /** Construct the sequence. */
  public A009387() {
    super(0, "log(1+tanh(tanh(x)))");
  }
}
