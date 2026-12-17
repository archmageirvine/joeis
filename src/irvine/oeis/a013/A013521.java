package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013521 Numerator of [x^(2n)] in the Taylor expansion cos(cosec(x)-cot(x))= 1-x^2/8 -7*x^4/384 -97*x^6/46080 -2063*x^8/10321920 -17803*x^10/1238630400 -....
 * @author Sean A. Irvine
 */
public class A013521 extends GfSequence {

  /** Construct the sequence. */
  public A013521() {
    super(0, 2, "cos(tan(x/2))");
  }
}
