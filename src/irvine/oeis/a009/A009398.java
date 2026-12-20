package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009398 Expansion of log(1+tanh(x)*tan(x)).
 * @author Sean A. Irvine
 */
public class A009398 extends EgfSequence {

  /** Construct the sequence. */
  public A009398() {
    super(0, 2, "log(1+tanh(x)*tan(x))");
  }
}
