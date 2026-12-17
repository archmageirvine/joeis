package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012916 cos(arcsin(x)+sin(x))=1-4/2!*x^2+16/4!*x^4-184/6!*x^6+1152/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012916 extends EgfSequence {

  /** Construct the sequence. */
  public A012916() {
    super(0, 2, "cos((asin(x)+sin(x)))");
  }
}
