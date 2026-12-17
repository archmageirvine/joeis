package irvine.oeis.a010;

import irvine.oeis.gf.EgfSequence;

/**
 * A010789 Expansion of -arcsin(log(cos(x))) = (1/2!)*x^2 + (2/4!)*x^4 + (31/6!)*x^6 + (692/8!)*x^8 + ...
 * @author Sean A. Irvine
 */
public class A010789 extends EgfSequence {

  /** Construct the sequence. */
  public A010789() {
    super(0, 2, "-asin(log(cos(x)))");
  }
}
