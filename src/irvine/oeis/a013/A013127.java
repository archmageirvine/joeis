package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013127 Expansion of e.g.f.: sec(tanh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+83/4!*x^4-460/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013127 extends EgfSequence {

  /** Construct the sequence. */
  public A013127() {
    super(0, "sec((tanh(x)+log(1+x)))");
  }
}
