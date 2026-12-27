package irvine.oeis.a352;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A352502 a(n) is the number of integers k in the interval 0..n such that k and n-k can be added without carries in balanced ternary.
 * @author Gregory Morse
 */
public class A352502 extends LambdaSequence {

  /** Construct the sequence. */
  public A352502() {
    super(0, n -> BalancedTernaryArithmetic.splits(n));
  }
}
