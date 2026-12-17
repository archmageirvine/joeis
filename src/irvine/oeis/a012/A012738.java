package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012738 exp(arctanh(x)*cos(x)) = 1+x+1/2!*x^2-3/4!*x^4+45/6!*x^6+504/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012738 extends EgfSequence {

  /** Construct the sequence. */
  public A012738() {
    super(0, "exp((atanh(x)*cos(x)))");
  }
}
