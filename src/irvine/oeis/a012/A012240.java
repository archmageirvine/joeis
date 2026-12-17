package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012240 -log(cos(tan(x)))=1/2!*x^2+10/4!*x^4+232/6!*x^6+10064/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012240 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012240() {
    super(0, 2, 2, "-log(cos(tan(x)))");
  }
}
