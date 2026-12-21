package irvine.oeis.base;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a003.A003849;

/**
 * The generalized Fibonacci direction word obtained by the two cumulative
 * sums modulo four of the mapped Fibonacci word.
 * @author Gregory Morse
 */
public class FibonacciTurnWord extends Sequence0 {

  private final Sequence mWord;
  private int mPosition = 0;
  private int mDirection = 1;

  /**
   * Construct the direction word.
   * @param order number of digits in the initial nontrivial Fibonacci word
   */
  protected FibonacciTurnWord(final int order) {
    // Applying 0 -> 0^(order-1)1, 1 -> 0 replaces the two seed blocks.
    mWord = new MorphismTransform(0, new A003849(), "0->" + "0".repeat(order - 1) + "1,1->0");
  }

  @Override
  public Z next() {
    final int position = mPosition;
    mPosition = (mPosition + mDirection) & 3;
    if (mWord.next().isZero()) {
      mDirection = 4 - mDirection;
    }
    return Z.valueOf(position);
  }
}
