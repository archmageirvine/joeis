package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A280913 Number of dots in International Morse numeral representation of n.
 * @author Gregory Morse
 */
public class A280913 extends LambdaSequence {

  /** Construct the sequence. */
  public A280913() {
    super(0, n -> Z.valueOf(dots(n)));
  }

  static long dots(long n) {
    long count = 0;
    while (n != 0) {
      final long d = n % 10;
      count += Math.min(d, 10 - d);
      n /= 10;
    }
    return count;
  }
}
