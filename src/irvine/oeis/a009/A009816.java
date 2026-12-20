package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009816 tanh(sinh(x)*tan(x)) = 2/2!*x^2 + 12/4!*x^4 - 98/6!*x^6 - 16968/8!*x^8 - ...
 * @author Sean A. Irvine
 */
public class A009816 extends EgfSequence {

  /** Construct the sequence. */
  public A009816() {
    super(0, 2, "tanh(sinh(x)*tan(x))");
  }
}
