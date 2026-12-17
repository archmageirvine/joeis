package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013318 arctanh(exp(x)-cos(x))=x+2/2!*x^2+3/3!*x^3+24/4!*x^4+165/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013318 extends EgfSequence {

  /** Construct the sequence. */
  public A013318() {
    super(0, "atanh((exp(x)-cos(x)))");
  }
}
