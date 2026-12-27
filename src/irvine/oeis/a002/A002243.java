package irvine.oeis.a002;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A002243 Numbers that are not the sum of 3 distinct triangular numbers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002243 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A002243() {
    super(1, 3, 3, 0, true, (n, c) -> c == 0);
  }
}
