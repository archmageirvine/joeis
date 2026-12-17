package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013438 sech(arcsin(x)-arctanh(x))=1-10/6!*x^6-840/8!*x^8-87750/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013438 extends EgfSequence {

  /** Construct the sequence. */
  public A013438() {
    super(0, 2, "sech((atanh(x)-asin(x)))");
  }
}
