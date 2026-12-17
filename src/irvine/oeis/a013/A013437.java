package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013437 sec(arcsin(x)-arctanh(x))=1+10/6!*x^6+840/8!*x^8+87750/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013437 extends EgfSequence {

  /** Construct the sequence. */
  public A013437() {
    super(0, 2, "sec((atanh(x)-asin(x)))");
  }
}
