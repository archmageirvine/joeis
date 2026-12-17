package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013077 arctanh(arcsinh(x)+log(x+1))=2*x-1/2!*x^2+17/3!*x^3-54/4!*x^4...
 * @author Sean A. Irvine
 */
public class A013077 extends EgfSequence {

  /** Construct the sequence. */
  public A013077() {
    super(0, "atanh((asinh(x)+log(1+x)))");
  }
}
