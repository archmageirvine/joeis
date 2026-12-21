package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325555 Number of necklace compositions of n with distinct differences up to sign.
 * @author Gregory Morse
 */
public class A325555 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325555() {
    super(1, Boundary.LINEAR, true, true);
  }
}
