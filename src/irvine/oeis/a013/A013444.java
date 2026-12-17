package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013444 cos(tan(x)-arctan(x))=1-160/6!*x^6+1792/8!*x^8-484224/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013444 extends EgfSequence {

  /** Construct the sequence. */
  public A013444() {
    super(0, 2, "cos((tan(x)-atan(x)))");
  }
}
