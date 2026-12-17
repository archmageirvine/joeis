package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013072 tan(arcsinh(x)+log(x+1))=2*x-1/2!*x^2+17/3!*x^3-54/4!*x^4+685/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013072 extends EgfSequence {

  /** Construct the sequence. */
  public A013072() {
    super(0, "tan((asinh(x)+log(1+x)))");
  }
}
