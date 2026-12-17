package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012330 tan(arcsin(x)*sin(x))=2/2!*x^2+280/6!*x^6+1344/8!*x^8+770848/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012330 extends EgfSequence {

  /** Construct the sequence. */
  public A012330() {
    super(0, 2, "tan((asin(x)*sin(x)))");
  }
}
