package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013012 Expansion of e.g.f.: log(cos(x)+arctan(x))=x-2/2!*x^2+3/3!*x^3-12/4!*x^4+73/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013012 extends EgfSequence {

  /** Construct the sequence. */
  public A013012() {
    super(0, "log((cos(x)+atan(x)))");
  }
}
