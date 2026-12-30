package irvine.oeis.a109;

import irvine.oeis.triangle.RowSumSequence;

/**
 * A109319 Row sums of triangle T=A109316 where T(n,k) = [T^2](n-1,k) + [T^2](n-2,k-1) and T^2 is the matrix square of A109316.
 * @author Gregory Morse
 */
public class A109319 extends RowSumSequence {

  /** Construct the sequence. */
  public A109319() {
    super(0, new A109316());
  }
}
