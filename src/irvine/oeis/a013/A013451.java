package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013451 E.g.f.: exp(tan(x)-tanh(x))=1+4/3!*x^3+160/6!*x^6+544/7!*x^7+17920/9!*x^9...
 * @author Sean A. Irvine
 */
public class A013451 extends EgfSequence {

  /** Construct the sequence. */
  public A013451() {
    super(0, "exp((tan(x)-tanh(x)))");
  }
}
