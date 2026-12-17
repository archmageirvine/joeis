package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009420 Expansion of log(1+x)*exp(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009420 extends EgfSequence {

  /** Construct the sequence. */
  public A009420() {
    super(0, "log(1+x)*exp(tanh(x))");
  }
}
