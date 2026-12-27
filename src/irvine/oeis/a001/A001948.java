package irvine.oeis.a001;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A001948 These numbers when multiplied by all powers of 4 give the numbers that are not the sums of 4 distinct squares.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A001948 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A001948() {
    super(1, 4, 4, 0, true, (n, c) -> n % 4 != 0 && c == 0);
  }
}
