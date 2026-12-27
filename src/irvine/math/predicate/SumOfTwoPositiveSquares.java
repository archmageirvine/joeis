package irvine.math.predicate;

import irvine.math.z.Z;

/**
 * Tests whether a number is a sum of two positive squares.
 * @author Gregory Morse
 */
public class SumOfTwoPositiveSquares extends AbstractPredicate {

  private final SumOfTwoSquares mSum = new SumOfTwoSquares();

  @Override
  public boolean is(final Z n) {
    if (n.signum() <= 0) {
      return false;
    }
    if (!n.isSquare()) {
      return mSum.is(n);
    }
    // When n is a square the axis representations are not allowed.
    final Z limit = n.shiftRight(1).sqrt();
    for (Z k = Z.ONE; k.compareTo(limit) <= 0; k = k.add(1)) {
      if (n.subtract(k.square()).isSquare()) {
        return true;
      }
    }
    return false;
  }
}
