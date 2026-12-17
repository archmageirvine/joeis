package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012618 arctanh(arcsinh(x)*tan(x))=2/2!*x^2+4/4!*x^4+350/6!*x^6+7208/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012618 extends EgfSequence {

  /** Construct the sequence. */
  public A012618() {
    super(0, 2, "atanh((asinh(x)*tan(x)))");
  }
}
