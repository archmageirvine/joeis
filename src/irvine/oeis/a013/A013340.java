package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013340 arctanh(exp(x)-sech(x))=x+2/2!*x^2+3/3!*x^3+20/4!*x^4+165/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013340 extends EgfSequence {

  /** Construct the sequence. */
  public A013340() {
    super(0, "atanh((exp(x)-sech(x)))");
  }
}
