package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012658 sech(tanh(x)*log(x+1))=1-12/4!*x^4+60/5!*x^5-90/6!*x^6+420/7!*x^7...
 * @author Sean A. Irvine
 */
public class A012658 extends EgfSequence {

  /** Construct the sequence. */
  public A012658() {
    super(0, "sech((tanh(x)*log(1+x)))");
  }
}
