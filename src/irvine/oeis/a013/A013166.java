package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013166 Expansion of e.g.f.: sech(arctanh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+45/4!*x^4-300/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013166 extends EgfSequence {

  /** Construct the sequence. */
  public A013166() {
    super(0, "sech((atanh(x)+log(1+x)))");
  }
}
