package irvine.oeis.a349;

import irvine.oeis.LatticeCurveSequence;

/**
 * A349040 a(n) is the X-coordinate of the n-th point of the terdragon curve; sequence A349041 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A349040 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A349040(final boolean y) {
    super(y, true, "A++A--A", "");
  }

  /** Construct the sequence. */
  public A349040() {
    this(false);
  }
}
