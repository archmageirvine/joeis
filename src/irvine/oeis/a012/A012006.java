package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012006 -arctanh(log(cos(x))) = 1/2!*x^2+2/4!*x^4+46/6!*x^6+1112/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012006 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012006() {
    super(0, 2, 2, "-atanh(log(cos(x)))");
  }
}
