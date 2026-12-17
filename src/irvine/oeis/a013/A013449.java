package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013449 exp(tan(x)-sinh(x))=1+1/3!*x^3+15/5!*x^5+10/6!*x^6+271/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013449 extends EgfSequence {

  /** Construct the sequence. */
  public A013449() {
    super(0, "exp((tan(x)-sinh(x)))");
  }
}
