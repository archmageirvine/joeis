package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A343603 For any positive number n, the balanced ternary representation of a(n) is obtained by right-rotating the balanced ternary representation of n until a nonzero digit appears again as the leftmost digit; a(0) = 0.
 * @author Gregory Morse
 */
public class A343603 extends LambdaSequence {

  /** Construct the sequence. */
  public A343603() {
    super(0, n -> BalancedTernaryArithmetic.rotate(n, false, true));
  }
}
