package irvine.oeis.a334;

import irvine.oeis.LatticeCurveSequence;

/**
 * A334483 a(n) is the X-coordinate of the n-th point of the Sierpinski arrowhead curve; sequence A334484 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334483 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A334483(final boolean y) {
    super(y, true, "A+B+A-B-A-B-A+B+A", "B-A-B+A+B+A+B-A-B");
  }

  /** Construct the sequence. */
  public A334483() {
    this(false);
  }
}
