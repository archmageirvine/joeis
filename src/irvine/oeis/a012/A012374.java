package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012374 sech(tan(x)*sin(x))=1-12/4!*x^4-120/6!*x^6+4368/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012374 extends EgfSequence {

  /** Construct the sequence. */
  public A012374() {
    super(0, 2, "sech((tan(x)*sin(x)))");
  }
}
