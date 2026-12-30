package irvine.oeis.a334;

import irvine.oeis.LatticeCurveSequence;

/**
 * A334485 a(n) is the X-coordinate of the n-th point of Gosper's flowsnake curve; sequence A334486 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A334485 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A334485(final boolean y) {
    super(y, true, "A+B++B-A--AA-B+", "-A+BB++B+A--A-B");
  }

  /** Construct the sequence. */
  public A334485() {
    this(false);
  }
}
