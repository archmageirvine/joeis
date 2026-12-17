package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013487 cos(cos(x)-sech(x))=1-560/8!*x^8+50400/10!*x^10-4403520/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013487 extends EgfSequence {

  /** Construct the sequence. */
  public A013487() {
    super(0, 2, "cos((cos(x)-sech(x)))");
  }
}
