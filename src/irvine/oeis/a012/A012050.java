package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012050 sech(sin(tanh(x)))=1-1/2!*x^2+17/4!*x^4-673/6!*x^6+48481/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012050 extends EgfSequence {

  /** Construct the sequence. */
  public A012050() {
    super(0, 2, "sech(sin(tanh(x)))");
  }
}
