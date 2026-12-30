package irvine.oeis.a328;

import irvine.oeis.a324.A324124;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A328866 Row sums of array A324124.
 * @author Gregory Morse
 */
public class A328866 extends RowSumSequence {

  /** Construct the sequence. */
  public A328866() {
    super(0, new A324124());
  }
}
