package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013405 sec(arcsin(x)-tan(x))=1+10/6!*x^6+392/8!*x^8+11814/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013405 extends EgfSequence {

  /** Construct the sequence. */
  public A013405() {
    super(0, 2, "sec((asin(x)-tan(x)))");
  }
}
