package irvine.oeis.a371;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A371267 Lexicographically latest sequence of distinct nonnegative integers such that the run lengths transforms of the balanced ternary expansions of n and of a(n) are the same.
 * @author Gregory Morse
 */
public class A371267 extends LambdaSequence {

  /** Construct the sequence. */
  public A371267() {
    super(0, n -> BalancedTernaryArithmetic.runs(n, true));
  }
}
