package irvine.oeis.a046;

import irvine.oeis.gf.GfSequence;

/**
 * A046990 Numerators of Taylor series for log(1/cos(x)). Also from log(cos(x)).
 * @author Sean A. Irvine
 */
public class A046990 extends GfSequence {

  /** Construct the sequence. */
  public A046990() {
    super(0, 2, "-log(cos(x))");
  }
}
