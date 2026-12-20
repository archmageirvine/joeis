package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009397 Expansion of log(1+tanh(x)*sinh(x)).
 * @author Sean A. Irvine
 */
public class A009397 extends EgfSequence {

  /** Construct the sequence. */
  public A009397() {
    super(0, 2, "log(1+tanh(x)*sinh(x))");
  }
}
