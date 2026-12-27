package irvine.oeis.a243;

import irvine.oeis.FinitePolygonalPartitions;

/**
 * A243582 Integers of the form 8k+7 (A004771) that cannot be written as sum of four distinct squares.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A243582 extends FinitePolygonalPartitions {

  /** Construct the sequence. */
  public A243582() {
    super(1, 4, 4, 0, true, (n, c) -> n % 8 == 7 && c == 0);
  }
}
