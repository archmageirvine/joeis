package irvine.oeis.a013;

import irvine.oeis.gf.GfSequence;

/**
 * A013570 Numerator of [x^n] of the Taylor series log(arctan(x)/log(x+1)).
 * @author Sean A. Irvine
 */
public class A013570 extends GfSequence {

  /** Construct the sequence. */
  public A013570() {
    super(1, "log((atan(x)/x)/(log(1+x)/x))");
  }
}
