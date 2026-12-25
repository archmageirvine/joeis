package irvine.oeis.a363;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363820 Moving the rightmost digit of a number to place it furthest to the left adds 9 to the number.
 * @author Gregory Morse
 */
public class A363820 extends LambdaSequence {

  /** Construct the sequence. */
  public A363820() {
    super(1, n -> n == 0 ? Z.ZERO : Z.TEN.pow(n / 9 + 2).subtract(1).divide(9)
      .multiply(n % 9 + 1).subtract(10));
  }
}
