package irvine.oeis.a267;

import irvine.oeis.BalancedDirectionalStrips;
import irvine.oeis.BalancedDirectionalStrips.Direction;
import irvine.oeis.BalancedDirectionalStrips.Rule;
import irvine.oeis.LambdaSequence;

/**
 * A267266 Number of 5Xn arrays containing n copies of 0..5-1 with every element equal to or 1 greater than any north, northeast or northwest neighbors modulo 5 and the upper left element equal to 0.
 * @author Gregory Morse
 */
public class A267266 extends LambdaSequence {

  /** Construct the sequence. */
  public A267266() {
    super(1, new BalancedDirectionalStrips(5, Rule.SAME_OR_NEXT, Direction.NORTH, Direction.NORTHEAST, Direction.NORTHWEST)::count);
  }
}
