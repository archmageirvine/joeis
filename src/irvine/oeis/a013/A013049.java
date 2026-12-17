package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013049 cos(sinh(x)+tan(x))=1-4/2!*x^2-8/4!*x^4+122/6!*x^6+5352/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013049 extends EgfSequence {

  /** Construct the sequence. */
  public A013049() {
    super(0, 2, "cos((sinh(x)+tan(x)))");
  }
}
