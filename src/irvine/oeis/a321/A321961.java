package irvine.oeis.a321;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A321961 Sums of antidiagonals of A321964.
 * @author Gregory Morse
 */
public class A321961 extends RowSumSequence {

  /** Construct the sequence. */
  public A321961() {
    super(0, new A321964());
  }
}
