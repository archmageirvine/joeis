package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012851 sec(sec(x)*arctanh(x))=1+1/2!*x^2+25/4!*x^4+1225/6!*x^6+108113/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012851 extends EgfSequence {

  /** Construct the sequence. */
  public A012851() {
    super(0, 2, "sec((sec(x)*atanh(x)))");
  }
}
