package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013436 cosh(arcsin(x)-arctanh(x))=1+10/6!*x^6+840/8!*x^8+87750/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013436 extends EgfSequence {

  /** Construct the sequence. */
  public A013436() {
    super(0, 2, "cosh((atanh(x)-asin(x)))");
  }
}
