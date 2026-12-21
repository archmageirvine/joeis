package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325556 Number of necklace compositions of n with distinct circular differences up to sign.
 * @author Gregory Morse
 */
public class A325556 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325556() {
    super(1, Boundary.CIRCULAR, true, true);
  }
}
