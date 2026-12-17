package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013245 Expansion of e.g.f.: sech(log(x+1)-tan(x))=1-3/4!*x^4-90/6!*x^6+168/7!*x^7-4095/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013245 extends EgfSequence {

  /** Construct the sequence. */
  public A013245() {
    super(0, "sech((log(1+x)-tan(x)))");
  }
}
