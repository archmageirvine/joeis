package irvine.oeis.a229;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A229083 Numbers k such that the distance between the k-th triangular number and the nearest square is at most 1.
 * @author Gregory Morse
 */
public class A229083 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A229083() {
    super(1, new long[] {0, 1, 1, 2, 1, -3, 1, -2, 1}, new long[] {1, -1, 0, 0, -6, 6, 0, 0, 1, -1});
  }
}
