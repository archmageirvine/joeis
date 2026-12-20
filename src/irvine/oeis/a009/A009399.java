package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009399 Expansion of log(1+tanh(x)*x).
 * @author Sean A. Irvine
 */
public class A009399 extends EgfSequence {

  /** Construct the sequence. */
  public A009399() {
    super(0, 2, "log(1+tanh(x)*x)");
  }
}
