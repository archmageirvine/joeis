package irvine.oeis.a160;

import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A160326 Number of ways to express n=0,1,2,... as the sum of two squares and a pentagonal number.
 * @author Gregory Morse
 */
public class A160326 extends SparseAdditiveCounts {

  /** Construct the sequence. */
  public A160326() {
    super(0, false, k -> (long) k * k, k -> (long) k * k, k -> k * (3L * k - 1) / 2);
  }
}
