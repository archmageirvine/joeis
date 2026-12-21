package irvine.oeis.a214;

import irvine.oeis.a028.A028412;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A214983 Antidiagonal sums of the array A028412.
 * @author Gregory Morse
 */
public class A214983 extends RowSumSequence {

  /** Construct the sequence. */
  public A214983() {
    super(1, new A028412());
  }
}
