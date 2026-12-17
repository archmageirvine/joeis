package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012908 cosh(arcsin(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+43/4!*x^4-170/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012908 extends EgfSequence {

  /** Construct the sequence. */
  public A012908() {
    super(0, "cosh((asin(x)+log(1+x)))");
  }
}
