package irvine.oeis.a058;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A058721 Number of simple matroids on n labeled points.
 * @author Gregory Morse
 */
public class A058721 extends RowSumSequence {

  /** Construct the sequence. */
  public A058721() {
    super(2, new A058720());
  }
}
