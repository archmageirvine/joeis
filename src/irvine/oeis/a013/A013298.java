package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013298 cos(log(x+1)-arctanh(x))=1-3/4!*x^4-90/6!*x^6-4515/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013298 extends EgfSequence {

  /** Construct the sequence. */
  public A013298() {
    super(0, 2, "cos((log(1+x)-atanh(x)))");
  }
}
