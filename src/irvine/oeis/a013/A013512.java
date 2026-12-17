package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013512 arctanh(sec(x)-sech(x))=2/2!*x^2+362/6!*x^6+1441682/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013512 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013512() {
    super(0, 2, 4, "atanh((sec(x)-sech(x)))");
  }
}
