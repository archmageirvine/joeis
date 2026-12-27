package irvine.oeis.a002;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A002097 Numbers that are not the sum of 3 nonzero triangular numbers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002097 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A002097() {
    super(1, 3, 3, 1, false, (n, c) -> c == 0);
  }
}
