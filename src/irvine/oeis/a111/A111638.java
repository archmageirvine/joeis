package irvine.oeis.a111;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A111638 Numbers having a unique partition into three positive triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A111638 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A111638() {
    super(1, 3, 3, 1, false, (n, c) -> c == 1);
  }
}
