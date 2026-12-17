package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013434 cos(arcsin(x)-arctanh(x))=1-10/6!*x^6-840/8!*x^8-87750/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013434 extends EgfSequence {

  /** Construct the sequence. */
  public A013434() {
    super(0, 2, "cos((atanh(x)-asin(x)))");
  }
}
