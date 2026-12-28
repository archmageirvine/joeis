package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403895 allocated for Karan Sharma.
 * @author Sean A. Irvine
 */
public class A403895 extends GfSequence {

  /** Construct the sequence. */
  public A403895() {
    super(0, "A003114(x)*A003106(x^36)");
  }
}
