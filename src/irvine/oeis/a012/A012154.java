package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012154 sech(tan(tan(x))) = 1-1/2!*x^2-11/4!*x^4-253/6!*x^6-9015/8!*x^8 ... .
 * @author Sean A. Irvine
 */
public class A012154 extends EgfSequence {

  /** Construct the sequence. */
  public A012154() {
    super(0, 2, "sech(tan(tan(x)))");
  }
}
