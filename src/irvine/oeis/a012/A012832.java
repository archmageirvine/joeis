package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012832 sec(sec(x)*arcsinh(x))=1+1/2!*x^2+13/4!*x^4+445/6!*x^6+24953/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012832 extends EgfSequence {

  /** Construct the sequence. */
  public A012832() {
    super(0, 2, "sec((sec(x)*asinh(x)))");
  }
}
