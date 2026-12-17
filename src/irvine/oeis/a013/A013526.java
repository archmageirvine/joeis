package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013526 Numerator of [x^(2n)] of the Taylor expansion cosh(cosec(x)-cot(x))=1 +x^2/8 +3*x^4/128 +59*x^6/15360 +871*x^8/1474560 +....
 * @author Sean A. Irvine
 */
public class A013526 extends GfSequence {

  /** Construct the sequence. */
  public A013526() {
    super(0, 2, "cosh(tan(x/2))");
  }
}
