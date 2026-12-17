package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012372 arctanh(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4+302/6!*x^6+8104/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012372 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012372() {
    super(0, 2, 2, "atanh((tan(x)*sin(x)))");
  }
}
