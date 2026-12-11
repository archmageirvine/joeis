package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267570 Number of 6 X n arrays containing n copies of 0..6-1 with every element equal to or 1 greater than any west or southwest neighbors modulo 6 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267570 extends LambdaSequence {

  /** Construct the sequence. */
  public A267570() {
    super(1, new BalancedDirectionalStrips(6, Rule.SAME_OR_NEXT, Direction.WEST, Direction.SOUTHWEST)::count);
  }
}
