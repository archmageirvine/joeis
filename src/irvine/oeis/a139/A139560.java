package irvine.oeis.a139;

import irvine.oeis.DifferenceSequence;

/**
 * A139560 Number of new segments added to the toothpick structure drawing at the n-th step (extensions of earlier segments are not considered).
 * segments are not considered).
 * @author Gregory Morse
 */
public class A139560 extends DifferenceSequence {

  /** Construct the sequence. */
  public A139560() {
    super(1, new A139252());
  }
}
