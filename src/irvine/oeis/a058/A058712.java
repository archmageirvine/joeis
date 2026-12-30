package irvine.oeis.a058;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A058712 Number of loopless matroids on n labeled points.
 * @author Gregory Morse
 */
public class A058712 extends RowSumSequence {

  /** Construct the sequence. */
  public A058712() {
    super(0, new A058710());
  }
}
