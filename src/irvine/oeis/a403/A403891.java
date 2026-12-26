package irvine.oeis.a403;

import irvine.oeis.gf.GfSequence;

/**
 * A403891 allocated for Karan Sharma.
 * @author Sean A. Irvine
 */
public class A403891 extends GfSequence {

  /** Construct the sequence. */
  public A403891() {
    super(0, "A003106(x)*A003106(x^24)");
  }
}
