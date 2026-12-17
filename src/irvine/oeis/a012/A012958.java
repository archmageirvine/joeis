package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012958 sec(tan(x)+arcsin(x))=1+4/2!*x^2+104/4!*x^4+6694/6!*x^6+801048/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012958 extends EgfSequence {

  /** Construct the sequence. */
  public A012958() {
    super(0, 2, "sec((tan(x)+asin(x)))");
  }
}
