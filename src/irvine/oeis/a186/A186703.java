package irvine.oeis.a186;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A186703 Balanced ternary non-Harshad numbers.
 * @author Gregory Morse
 */
public class A186703 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A186703() {
    super(1, 1, n -> BalancedTernaryArithmetic.nonHarshad(n));
  }
}
