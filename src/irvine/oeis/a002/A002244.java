package irvine.oeis.a002;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A002244 Numbers that are not the sum of 3 distinct nonzero triangular numbers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002244 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A002244() {
    super(1, 3, 3, 1, true, (n, c) -> c == 0);
  }
}
