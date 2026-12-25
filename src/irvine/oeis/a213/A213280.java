package irvine.oeis.a213;

import irvine.oeis.PermutationCycleCounter;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A213280 Triangle read by rows: T(n,k) (n&gt;=1, 1 &lt;= k &lt;= n) = number of permutations of [1..n] in which none of the cycle lengths are divisible by k.
 * @author Gregory Morse
 */
public class A213280 extends LambdaTriangle {

  /** Construct the sequence. */
  public A213280() {
    super(1, 1, 1, (n, k) -> PermutationCycleCounter.multiples(n, k, false));
  }
}
