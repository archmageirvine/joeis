package irvine.oeis.a403;

import irvine.oeis.FilterPositionSequence;

/**
 * A403956 Numbers k such that A403954(k) is a square.
 * @author Sean A. Irvine
 */
public class A403956 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A403956() {
    super(1, new A403954(), SQUARE);
  }
}
