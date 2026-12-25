package irvine.oeis.a373;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A373344 Antidiagonal sums of A373343.
 * @author Gregory Morse
 */
public class A373344 extends RowSumSequence {

  /** Construct the sequence. */
  public A373344() {
    super(1, new A373343());
  }
}
