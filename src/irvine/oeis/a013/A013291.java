package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013291 Expansion of e.g.f.: cosh(log(x+1)-tanh(x))=1+3/4!*x^4-40/5!*x^5+250/6!*x^6-1008/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013291 extends EgfSequence {

  /** Construct the sequence. */
  public A013291() {
    super(0, "cosh((log(1+x)-tanh(x)))");
  }
}
