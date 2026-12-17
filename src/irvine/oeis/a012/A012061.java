package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012061 sec(sin(arctanh(x)))=1+1/2!*x^2+9/4!*x^4+201/6!*x^6+7921/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012061 extends EgfSequence {

  /** Construct the sequence. */
  public A012061() {
    super(0, 2, "sec(sin(atanh(x)))");
  }
}
