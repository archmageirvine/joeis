package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012073 sec(arcsin(arcsin(x)))=1+1/2!*x^2+13/4!*x^4+469/6!*x^6+32985/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012073 extends EgfSequence {

  /** Construct the sequence. */
  public A012073() {
    super(0, 2, "sec(asin(asin(x)))");
  }
}
