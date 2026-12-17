package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013355 cos(sin(x)-tan(x))=1-90/6!*x^6-2520/8!*x^8-126630/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013355 extends EgfSequence {

  /** Construct the sequence. */
  public A013355() {
    super(0, 2, "cos((sin(x)-tan(x)))");
  }
}
