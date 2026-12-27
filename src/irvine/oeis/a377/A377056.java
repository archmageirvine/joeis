package irvine.oeis.a377;

import irvine.oeis.a175.A175804;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A377056 Antidiagonal-sums of the array A175804(n,k) = n-th term of k-th differences of partition numbers (A000041).
 * @author Gregory Morse
 */
public class A377056 extends RowSumSequence {

  /** Construct the sequence. */
  public A377056() {
    super(0, new A175804());
  }
}
