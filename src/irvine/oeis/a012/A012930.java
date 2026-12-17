package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012930 arcsinh(tan(x)+log(x+1)) = 2*x-1/2!*x^2-4/3!*x^3+18/4!*x^4+138/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012930 extends EgfSequence {

  /** Construct the sequence. */
  public A012930() {
    super(0, "asinh((tan(x)+log(1+x)))");
  }
}
