package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013138 cos(tanh(x)+tan(x))=1-4/2!*x^2+16/4!*x^4-448/6!*x^6+14592/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013138 extends EgfSequence {

  /** Construct the sequence. */
  public A013138() {
    super(0, 2, "cos((tanh(x)+tan(x)))");
  }
}
