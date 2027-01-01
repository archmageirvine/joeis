package irvine.oeis.a404;

import irvine.oeis.gf.GfSequence;

/**
 * A404061 allocated for James Baker.
 * @author Sean A. Irvine
 */
public class A404061 extends GfSequence {

  /** Construct the sequence. */
  public A404061() {
    super(0, "(1 + 13*x + 21*x^2 + 5*x^3)/(1 - x)^3");
  }
}
