package irvine.oeis.a268;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A268120 Number of 4Xn arrays containing n copies of 0..4-1 with every element equal to or 1 greater than any north or west neighbors modulo 4 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A268120 extends LambdaSequence {

  /** Construct the sequence. */
  public A268120() {
    super(1, new BalancedDirectionalStrips(4, Rule.SAME_OR_NEXT, Direction.NORTH, Direction.WEST)::count);
  }
}
