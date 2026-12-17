package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012335 tanh(arcsin(x)*sin(x))=2/2!*x^2-200/6!*x^6+1344/8!*x^8+367648/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012335 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012335() {
    super(0, 2, 2, "tanh((asin(x)*sin(x)))");
  }
}
