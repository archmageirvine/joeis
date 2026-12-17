package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012331 arctan(arcsin(x)*sin(x))=2/2!*x^2-200/6!*x^6+1344/8!*x^8+609568/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012331 extends EgfSequence {

  /** Construct the sequence. */
  public A012331() {
    super(0, 2, "atan((asin(x)*sin(x)))");
  }
}
