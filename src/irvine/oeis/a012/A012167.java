package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012167 cosh(tan(arcsinh(x)))=1+1/2!*x^2+5/4!*x^4+61/6!*x^6+937/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012167 extends EgfSequence {

  /** Construct the sequence. */
  public A012167() {
    super(0, 2, "cosh(tan(asinh(x)))");
  }
}
