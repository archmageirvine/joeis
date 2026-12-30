package irvine.oeis.a340;

import irvine.oeis.LatticeCurveSequence;

/**
 * A340320 a(n) is the X-coordinate of the n-th point of a variant of the quadratic Koch curve. Sequence A340321 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A340320 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A340320(final boolean y) {
    super(y, false, "A+B-A-B+A", "B-A+B+A-B");
  }

  /** Construct the sequence. */
  public A340320() {
    this(false);
  }
}
