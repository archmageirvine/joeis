package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013397 exp(arcsin(x)-log(x+1))=1+1/2!*x^2-1/3!*x^3+9/4!*x^4-25/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013397 extends EgfSequence {

  /** Construct the sequence. */
  public A013397() {
    super(0, "exp((asin(x)-log(1+x)))");
  }
}
