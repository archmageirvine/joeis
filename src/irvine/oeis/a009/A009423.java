package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009423 Expansion of log(1+x)*log(1+tanh(x)).
 * @author Sean A. Irvine
 */
public class A009423 extends EgfSequence {

  /** Construct the sequence. */
  public A009423() {
    super(0, "log(1+x)*log(1+tanh(x))");
  }
}
