package irvine.oeis.a058;

import irvine.oeis.gf.EgfSequence;

/**
 * A058349 Number of connected labeled series-parallel posets on n nodes.
 * @author Sean A. Irvine
 */
public class A058349 extends EgfSequence {

  /** Construct the sequence. */
  public A058349() {
    super(1, "reversion(x+2*(1-cosh(x)))");
  }
}
