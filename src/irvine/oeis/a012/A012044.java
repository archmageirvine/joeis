package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012044 sec(sin(arcsinh(x)))=1+1/2!*x^2-3/4!*x^4+21/6!*x^6-647/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012044 extends EgfSequence {

  /** Construct the sequence. */
  public A012044() {
    super(0, 2, "sec(sin(asinh(x)))");
  }
}
