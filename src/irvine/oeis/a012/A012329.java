package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012329 arcsin(arcsin(x)*sin(x))=2/2!*x^2+160/6!*x^6+1344/8!*x^8+458368/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012329 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012329() {
    super(0, 2, 2, "asin((asin(x)*sin(x)))");
  }
}
