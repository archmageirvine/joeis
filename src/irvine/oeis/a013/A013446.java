package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013446 cosh(tan(x)-arctan(x))=1+160/6!*x^6-1792/8!*x^8+484224/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013446 extends EgfSequence {

  /** Construct the sequence. */
  public A013446() {
    super(0, 2, "cosh((tan(x)-atan(x)))");
  }
}
