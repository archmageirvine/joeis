package irvine.oeis.a007;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A007527 Numbers that are not the sum of 4 hexagonal numbers.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A007527 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A007527() {
    super(1, 6, 4, 0, false, (n, c) -> c == 0);
  }
}
