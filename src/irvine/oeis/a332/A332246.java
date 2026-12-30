package irvine.oeis.a332;

import irvine.oeis.LatticeCurveSequence;

/**
 * A332246 a(n) is the X-coordinate of the n-th point of the Minkowski sausage (or Minkowski curve). Sequence A332247 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A332246 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A332246(final boolean y) {
    super(y, false, "A+A-A-AA+A+A-A", "");
  }

  /** Construct the sequence. */
  public A332246() {
    this(false);
  }
}
