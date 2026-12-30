package irvine.oeis.a349;

import irvine.oeis.LatticeCurveSequence;

/**
 * A349195 a(n) is the X-coordinate of the n-th point of the R5 dragon curve; A349196 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A349195 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A349195(final boolean y) {
    super(y, false, "A+A+A-A-A", "");
  }

  /** Construct the sequence. */
  public A349195() {
    this(false);
  }
}
