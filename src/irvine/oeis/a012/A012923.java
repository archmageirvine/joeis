package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012923 sech(arcsin(x)+sin(x))=1-4/2!*x^2+80/4!*x^4-4024/6!*x^6+373376/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012923 extends EgfSequence {

  /** Construct the sequence. */
  public A012923() {
    super(0, 2, "sech((asin(x)+sin(x)))");
  }
}
