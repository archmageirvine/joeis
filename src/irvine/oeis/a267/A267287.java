package irvine.oeis.a267;

import irvine.oeis.BalancedDiagonalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267287 Number of 7Xn arrays containing n copies of 0..7-1 with every element equal to or 1 greater than any southwest or northwest neighbors modulo 7 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267287 extends LambdaSequence {

  /** Construct the sequence. */
  public A267287() {
    super(1, new BalancedDiagonalStrips(7, Rule.SAME_OR_NEXT, Direction.SOUTHWEST, Direction.NORTHWEST)::count);
  }
}
