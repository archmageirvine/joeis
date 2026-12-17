package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013128 Expansion of e.g.f.: sech(tanh(x)+log(x+1))=1-4/2!*x^2+6/3!*x^3+77/4!*x^4-340/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013128 extends EgfSequence {

  /** Construct the sequence. */
  public A013128() {
    super(0, "sech((tanh(x)+log(1+x)))");
  }
}
