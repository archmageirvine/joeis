package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013296 tan(arctanh(x)-log(x+1)) = 1/2!*x^2 + 6/4!*x^4 + 150/6!*x^6 + 7560/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013296 extends EgfSequence {

  /** Construct the sequence. */
  public A013296() {
    super(0, 2, "tan((atanh(x)-log(1+x)))");
  }
}
