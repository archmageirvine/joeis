package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012921 cosh(arcsin(x)+sin(x))=1+4/2!*x^2+16/4!*x^4+184/6!*x^6+8320/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012921 extends EgfSequence {

  /** Construct the sequence. */
  public A012921() {
    super(0, 2, "cosh((asin(x)+sin(x)))");
  }
}
