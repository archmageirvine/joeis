package irvine.oeis.a260;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A260090 Maximum number of kings on an n X n chessboard such that no king attacks more than one other king.
 * @author Gregory Morse
 */
public class A260090 extends LambdaSequence {

  /** Construct the sequence. */
  public A260090() {
    super(1, n -> n == 3 ? Z.FOUR : Z.valueOf(n).multiply(Z.valueOf(n).add(2))
      .add(n % 3 == 2 ? 1 : 0).divide(3).subtract(n % 6 == 2 ? 1 : 0));
  }
}
