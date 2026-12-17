package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013054 sec(sinh(x)+tan(x))=1+4/2!*x^2+104/4!*x^4+6598/6!*x^6+778200/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013054 extends EgfSequence {

  /** Construct the sequence. */
  public A013054() {
    super(0, 2, "sec((sinh(x)+tan(x)))");
  }
}
