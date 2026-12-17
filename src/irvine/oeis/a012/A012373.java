package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012373 sec(tan(x)*sin(x))=1+12/4!*x^4+120/6!*x^6+12432/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012373 extends EgfSequence {

  /** Construct the sequence. */
  public A012373() {
    super(0, 2, "sec((tan(x)*sin(x)))");
  }
}
