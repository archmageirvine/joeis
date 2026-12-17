package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012062 sech(sin(arctanh(x)))=1-1/2!*x^2+1/4!*x^4-1/6!*x^6+449/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012062 extends EgfSequence {

  /** Construct the sequence. */
  public A012062() {
    super(0, 2, "sech(sin(atanh(x)))");
  }
}
