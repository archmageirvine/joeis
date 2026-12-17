package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012968 arctanh(arctan(x)+log(x+1))=2*x-1/2!*x^2+16/3!*x^3-54/4!*x^4+876/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012968 extends EgfSequence {

  /** Construct the sequence. */
  public A012968() {
    super(0, "atanh((atan(x)+log(1+x)))");
  }
}
