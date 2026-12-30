package irvine.oeis.a340;

import irvine.oeis.LatticeCurveSequence;

/**
 * A340327 a(n) is the X-coordinate of the n-th point of a variant of the quadratic Koch curve. Sequence A340328 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A340327 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A340327(final boolean y) {
    super(y, false, "A+A-F-A+A", "");
  }

  /** Construct the sequence. */
  public A340327() {
    this(false);
  }
}
