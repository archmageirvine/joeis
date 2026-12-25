package irvine.oeis.a143;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A143406 Number of forests of labeled rooted trees of height at most 1, with n labels, where each root contains a nonempty set of labels of equal size, also row sums of A143398.
 * @author Gregory Morse
 */
public class A143406 extends RowSumSequence {
  /** Construct the sequence. */
  public A143406() {
    super(0, new A143398());
  }
}
