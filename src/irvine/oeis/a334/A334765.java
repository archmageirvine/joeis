package irvine.oeis.a334;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A334765 Numbers m such that the numbers of 1's in the binary expansion of m equals the negative sum of balanced ternary trits of m.
 * @author Gregory Morse
 */
public class A334765 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A334765() {
    super(1, 0, n -> Long.bitCount(n) == -BalancedTernaryArithmetic.digitSum(n));
  }
}
