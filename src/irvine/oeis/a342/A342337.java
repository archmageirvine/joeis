package irvine.oeis.a342;

import irvine.oeis.recur.PowerOfTwoNeighborCompositions;

/**
 * A342337 Number of integer partitions of n with all adjacent parts (x, y) satisfying either x = y or x = 2y.
 * @author Gregory Morse
 */
public class A342337 extends PowerOfTwoNeighborCompositions {

  /** Construct the sequence. */
  public A342337() {
    super(true, true);
  }
}
