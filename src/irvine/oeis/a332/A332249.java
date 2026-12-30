package irvine.oeis.a332;

import irvine.oeis.LatticeCurveSequence;

/**
 * A332249 a(n) is the X-coordinate of the n-th point of the quadratic Koch curve. Sequence A332250 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A332249 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A332249(final boolean y) {
    super(y, false, "A+A-A-A+A", "");
  }

  /** Construct the sequence. */
  public A332249() {
    this(false);
  }
}
