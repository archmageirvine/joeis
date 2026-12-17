package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009409 Expansion of log(1+x)*cos(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009409 extends EgfSequence {

  /** Construct the sequence. */
  public A009409() {
    super(0, "log(1+x)*cos(tanh(x))");
  }
}
