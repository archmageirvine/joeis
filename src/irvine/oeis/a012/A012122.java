package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012122 sech(arcsin(arcsinh(x)))=1-1/2!*x^2+5/4!*x^4-109/6!*x^6+4073/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012122 extends EgfSequence {

  /** Construct the sequence. */
  public A012122() {
    super(0, 2, "sech(asin(asinh(x)))");
  }
}
