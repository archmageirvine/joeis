package irvine.oeis.a377;

import irvine.oeis.transform.SingleTransformSequence;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A377035 Antidiagonal-sums of the absolute value of the array A377033(n,k) = n-th term of the k-th differences of the composite numbers (A002808).
 * @author Gregory Morse
 */
public class A377035 extends RowSumSequence {

  /** Construct the sequence. */
  public A377035() {
    super(1, new SingleTransformSequence(0, (a, n) -> a.abs(), new A377033()));
  }
}
