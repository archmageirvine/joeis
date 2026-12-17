package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013527 Numerator of [x^(2n)] of the Taylor expansion sec(cosec(x)-cot(x)) = 1+ x^2/8 +13*x^4/384 +397*x^6/46080 +4453*x^8/2064384 + ... .
 * @author Sean A. Irvine
 */
public class A013527 extends GfSequence {

  /** Construct the sequence. */
  public A013527() {
    super(0, 2, "sec(tan(x/2))");
  }
}
