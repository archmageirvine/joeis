package irvine.oeis.a335;

import irvine.oeis.LatticeCurveSequence;

/**
 * A335358 a(n) is the X-coordinate of the n-th point of the Koch curve; sequence A335359 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A335358 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A335358(final boolean y) {
    super(y, true, "A+A--A+A", "");
  }

  /** Construct the sequence. */
  public A335358() {
    this(false);
  }
}
