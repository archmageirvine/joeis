package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012924 exp(tan(x)+log(x+1))=1+2*x+3/2!*x^2+6/3!*x^3+21/4!*x^4+82/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012924 extends EgfSequence {

  /** Construct the sequence. */
  public A012924() {
    super(0, "exp((tan(x)+log(1+x)))");
  }
}
