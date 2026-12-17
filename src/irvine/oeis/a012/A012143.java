package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012143 cosh(arcsin(arctanh(x)))=1+1/2!*x^2+13/4!*x^4+469/6!*x^6+33433/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012143 extends EgfSequence {

  /** Construct the sequence. */
  public A012143() {
    super(0, 2, "cosh(asin(atanh(x)))");
  }
}
