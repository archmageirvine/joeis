package irvine.oeis.a210;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A210840 Sum of the 8th powers of the digits of n.
 * @author Gregory Morse
 */
public class A210840 extends LambdaSequence {

  /** Construct the sequence. */
  public A210840() {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (final char c : n.toString().toCharArray()) {
        sum = sum.add(Z.valueOf(c - '0').pow(8));
      }
      return sum;
    });
  }
}
