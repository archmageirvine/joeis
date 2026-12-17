package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012008 sec(log(cos(x)))= 1+3/4!*x^4+30/6!*x^6+1113/8!*x^8+50460/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012008 extends EgfSequence {

  /** Construct the sequence. */
  public A012008() {
    super(0, 2, "sec(log(cos(x)))");
  }
}
