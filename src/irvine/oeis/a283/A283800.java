package irvine.oeis.a283;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A283800 Numbers such that the sum of trits of its balanced ternary representation is 1 or -1.
 * @author Gregory Morse
 */
public class A283800 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A283800() {
    super(1, 1, n -> Math.abs(BalancedTernaryArithmetic.digitSum(n)) == 1);
  }
}
