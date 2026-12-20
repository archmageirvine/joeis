package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009819 tanh(tan(x)*tan(x))=2/2!*x^2+16/4!*x^4+32/6!*x^6-18944/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009819 extends EgfSequence {

  /** Construct the sequence. */
  public A009819() {
    super(0, 2, "tanh(tan(x)*tan(x))");
  }
}
