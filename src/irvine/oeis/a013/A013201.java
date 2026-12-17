package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013201 log(sech(x)+log(x+1)) = x - 3/2!*x^2 + 10/3!*x^3 - 51/4!*x^4 + 373/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A013201 extends EgfSequence {

  /** Construct the sequence. */
  public A013201() {
    super(0, "log((sech(x)+log(1+x)))");
  }
}
