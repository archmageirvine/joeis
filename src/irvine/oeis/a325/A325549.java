package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325549 Number of necklace compositions of n with distinct circular differences.
 * @author Gregory Morse
 */
public class A325549 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325549() {
    super(1, Boundary.CIRCULAR, false, true);
  }
}
