package irvine.oeis.a369;

import irvine.oeis.gf.GfSequence;

/**
 * A369930 Number of achiral noncrossing partitions composed of n blocks of size 4.
 * @author Sean A. Irvine
 */
public class A369930 extends GfSequence {

  /** Construct the sequence. */
  public A369930() {
    super(0, "1/(1 - x*A002293(x^2)^2)");
  }
}
