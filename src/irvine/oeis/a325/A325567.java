package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325567 a(1) = 1; for n &gt; 1, a(n) is the largest proper divisor d of n such that A048720(A065621(d),n/d) is equal to n.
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
