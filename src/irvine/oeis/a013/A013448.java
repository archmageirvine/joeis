package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013448 sech(tan(x)-arctan(x))=1-160/6!*x^6+1792/8!*x^8-484224/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013448 extends EgfSequence {

  /** Construct the sequence. */
  public A013448() {
    super(0, 2, "sech((tan(x)-atan(x)))");
  }
}
