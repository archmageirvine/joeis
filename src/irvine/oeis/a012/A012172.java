package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012172 sec(tan(tanh(x)))=1+1/2!*x^2+5/4!*x^4+13/6!*x^6+41/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012172 extends EgfSequence {

  /** Construct the sequence. */
  public A012172() {
    super(0, 2, "sec(tan(tanh(x)))");
  }
}
