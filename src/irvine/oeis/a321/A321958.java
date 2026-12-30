package irvine.oeis.a321;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A321958 Sums of antidiagonals of A321960.
 * @author Gregory Morse
 */
public class A321958 extends RowSumSequence {

  /** Construct the sequence. */
  public A321958() {
    super(0, new A321960());
  }
}
