package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012049 sec(sin(tanh(x))) = 1+1/2!*x^2-7/4!*x^4+73/6!*x^6+209/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012049 extends EgfSequence {

  /** Construct the sequence. */
  public A012049() {
    super(0, 2, "sec(sin(tanh(x)))");
  }
}
