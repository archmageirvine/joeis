package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012134 exp(arcsin(arctanh(x)))=1+x+1/2!*x^2+4/3!*x^3+13/4!*x^4+84/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012134 extends EgfSequence {

  /** Construct the sequence. */
  public A012134() {
    super(0, "exp(asin(atanh(x)))");
  }
}
