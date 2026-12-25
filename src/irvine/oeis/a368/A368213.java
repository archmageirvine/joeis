package irvine.oeis.a368;

import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A368213 Triangular array read by rows: Number of permutations of [n] that factor into exactly k-cycles, ordered by n (rows) and divisors k of n (columns).
 * @author Gregory Morse
 */
public class A368213 extends LambdaTriangle {

  /** Construct the sequence. */
  public A368213() {
    super(1, 1, 1, PermutationCycleCounter::monoCycleCount);
  }
}
