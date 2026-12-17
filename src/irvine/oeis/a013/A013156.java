package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013156 sin(arctanh(x) + log(x+1)) = 2*x - 1/2!*x^2 - 4/3!*x^3 + 18/4!*x^4 - 110/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A013156 extends EgfSequence {

  /** Construct the sequence. */
  public A013156() {
    super(0, "sin((atanh(x)+log(1+x)))");
  }
}
