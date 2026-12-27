package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A343600 For any positive number n, the ternary representation of a(n) is obtained by left-rotating the ternary representation of n until a nonzero digit appears again as the leftmost digit; a(0) = 0.
 * @author Gregory Morse
 */
public class A343600 extends LambdaSequence {

  /** Construct the sequence. */
  public A343600() {
    super(0, n -> BalancedTernaryArithmetic.rotate(n, true, false));
  }
}
