package irvine.oeis.a371;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A371263 The run lengths transform of the balanced ternary expansion of n corresponds to the run lengths transform of the binary expansion of a(n).
 * @author Gregory Morse
 */
public class A371263 extends LambdaSequence {

  /** Construct the sequence. */
  public A371263() {
    super(0, n -> BalancedTernaryArithmetic.runs(n, false));
  }
}
