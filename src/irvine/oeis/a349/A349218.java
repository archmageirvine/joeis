package irvine.oeis.a349;

import irvine.oeis.LatticeCurveSequence;

/**
 * A349218 a(n) is the X-coordinate of the n-th point of the 7-dragon curve; sequence A349219 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A349218 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A349218(final boolean y) {
    super(y, true, "A++A--A--A++A++A--A", "");
  }

  /** Construct the sequence. */
  public A349218() {
    this(false);
  }
}
