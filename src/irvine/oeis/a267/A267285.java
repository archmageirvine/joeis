package irvine.oeis.a267;

import irvine.oeis.BalancedDiagonalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267285 Number of 5 X n arrays containing n copies of 0..5-1 with every element equal to or 1 greater than any southwest or northwest neighbors modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267285 extends LambdaSequence {

  /** Construct the sequence. */
  public A267285() {
    super(1, new BalancedDiagonalStrips(5, Rule.SAME_OR_NEXT, Direction.SOUTHWEST, Direction.NORTHWEST)::count);
  }
}
