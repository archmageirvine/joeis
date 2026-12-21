package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325552 Number of compositions of n with distinct differences up to sign.
 * @author Gregory Morse
 */
public class A325552 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325552() {
    super(0, Boundary.LINEAR, true, false);
  }
}
