package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012606 arctanh(arcsinh(x)*arcsin(x))=2/2!*x^2+328/6!*x^6+1356192/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012606 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012606() {
    super(0, 2, 4, "atanh((asinh(x)*asin(x)))");
  }
}
