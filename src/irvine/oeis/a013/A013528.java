package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013528 Numerator of [x^(2n)] of the Taylor series sech(cosec(x)-cot(x)) = 1 -x^2/8 -x^4/128 +x^6/15360 +19*x^8/294912 +25031*x^10/3715891200+... .
 * @author Sean A. Irvine
 */
public class A013528 extends GfSequence {

  /** Construct the sequence. */
  public A013528() {
    super(0, 2, "sech(tan(x/2))");
  }
}
