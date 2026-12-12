package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267202 Number of 4Xn arrays containing n copies of 0..4-1 with every element equal to or 1 greater than any north, southwest or northwest neighbors modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267202 extends LambdaSequence {

  /** Construct the sequence. */
  public A267202() {
    super(1, new BalancedDirectionalStrips(4, Rule.SAME_OR_NEXT, Direction.NORTH, Direction.SOUTHWEST, Direction.NORTHWEST)::count);
  }
}
