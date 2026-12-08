package irvine.oeis.a379;

import irvine.oeis.SquareDistanceLocalSequence;

/**
 * A379802 Indices k such that A377091(k) is immediately followed by A377091(k+1) = -A377091(k).
 * @author Gregory Morse
 */
public class A379802 extends SquareDistanceLocalSequence {

  /** Construct the sequence. */
  public A379802() {
    super(Measure.OPPOSITE_INDEX);
  }
}
