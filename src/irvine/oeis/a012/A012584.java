package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012584 exp(arcsinh(x)*exp(x))=1+x+3/2!*x^2+9/3!*x^3+33/4!*x^4+145/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012584 extends EgfSequence {

  /** Construct the sequence. */
  public A012584() {
    super(0, "exp((asinh(x)*exp(x)))");
  }
}
