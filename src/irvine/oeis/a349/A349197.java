package irvine.oeis.a349;

import irvine.oeis.LatticeCurveSequence;

/**
 * A349197 a(n) is the X-coordinate of the n-th point of the alternate terdragon curve; sequence A349198 gives Y-coordinates.
 * @author Gregory Morse
 */
public class A349197 extends LatticeCurveSequence {

  /**
   * Construct the series.
   * @param y use the second coordinate
   */
  protected A349197(final boolean y) {
    super(y, true, "A++A--A--A++A--A++A++A--A", "");
  }

  /** Construct the sequence. */
  public A349197() {
    this(false);
  }
}
