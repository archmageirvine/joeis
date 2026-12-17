package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012336 arctanh(arcsin(x)*sin(x))=2/2!*x^2+280/6!*x^6+1344/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012336 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012336() {
    super(0, 2, 2, "atanh((asin(x)*sin(x)))");
  }
}
