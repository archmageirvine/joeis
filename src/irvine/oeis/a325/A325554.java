package irvine.oeis.a325;

import irvine.oeis.DistinctCompositionDifferences;

/**
 * A325554 Number of necklace compositions of n with distinct differences.
 * @author Gregory Morse
 */
public class A325554 extends DistinctCompositionDifferences {

  /** Construct the sequence. */
  public A325554() {
    super(1, Boundary.LINEAR, false, true);
  }
}
