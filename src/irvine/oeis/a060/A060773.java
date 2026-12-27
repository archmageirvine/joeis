package irvine.oeis.a060;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A060773 Numbers having a unique partition into three nonnegative triangular numbers.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A060773 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A060773() {
    super(0, 3, 3, 0, false, (n, c) -> c == 1);
  }
}
