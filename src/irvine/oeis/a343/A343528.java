package irvine.oeis.a343;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A343528 Number of ways to write n as x^4 + T(y)^2 + T(z) + 2^w, where x,y,z are nonnegative integers, w is a positive integer, and T(m) denotes the triangular number m*(m+1)/2.
 * @author Gregory Morse
 */
public class A343528 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A343528() {
    super(1, false, k -> (long) k * k * k * k, k -> (k * (k + 1L) / 2) * (k * (k + 1L) / 2), k -> k * (k + 1L) / 2, k -> 1L << (k + 1));
  }
}
