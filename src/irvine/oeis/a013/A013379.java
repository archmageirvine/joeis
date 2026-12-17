package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013379 Expansion of e.g.f.: exp(sin(x)-tanh(x))=1+1/3!*x^3-15/5!*x^5+10/6!*x^6+271/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013379 extends EgfSequence {

  /** Construct the sequence. */
  public A013379() {
    super(0, "exp((sin(x)-tanh(x)))");
  }
}
