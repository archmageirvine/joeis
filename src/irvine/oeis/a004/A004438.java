package irvine.oeis.a004;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A004438 Numbers that are not the sum of 5 distinct squares.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A004438 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A004438() {
    super(1, 4, 5, 0, true, (n, c) -> c == 0);
  }
}
