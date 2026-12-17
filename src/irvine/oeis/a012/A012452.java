package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012452 arctanh(arctan(x)*tan(x))=2/2!*x^2+400/6!*x^6-2688/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012452 extends EgfSequence {

  /** Construct the sequence. */
  public A012452() {
    super(0, 2, "atanh((atan(x)*tan(x)))");
  }
}
