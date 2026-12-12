package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325567
 * @author Gregory Morse
 */
public class A325567 extends LambdaSequence {

  /**
   * Return the greatest qualifying proper divisor.
   * @param n argument
   * @return divisor
   */
  public static Z largestProper(final Z n) {
    return A325566.largest(n, true);
  }

  /** Construct the sequence. */
  public A325567() {
    super(1, n -> largestProper(Z.valueOf(n)));
  }
}
