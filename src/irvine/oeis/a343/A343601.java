package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.BalancedTernaryArithmetic;

/**
 * A343601 For any positive number n, the ternary representation of a(n) is obtained by right-rotating the ternary representation of n until a nonzero digit appears again as the leftmost digit; a(0) = 0.
 * @author Gregory Morse
 */
public class A343601 extends LambdaSequence {

  /** Construct the sequence. */
  public A343601() {
    super(0, n -> BalancedTernaryArithmetic.rotate(n, false, false));
  }
}
