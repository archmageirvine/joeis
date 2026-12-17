package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012932 Arctanh(tan(x)+log(x+1)) = 2*x - 1/2!*x^2 + 20/3!*x^3 - 54/4!*x^4 + 1188/5!*x^5 + ...
 * @author Sean A. Irvine
 */
public class A012932 extends EgfSequence {

  /** Construct the sequence. */
  public A012932() {
    super(0, "atanh((tan(x)+log(1+x)))");
  }
}
