package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012621 sech(arcsinh(x)*tan(x))=1-12/4!*x^4-120/6!*x^6+1680/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012621 extends EgfSequence {

  /** Construct the sequence. */
  public A012621() {
    super(0, 2, "sech((asinh(x)*tan(x)))");
  }
}
