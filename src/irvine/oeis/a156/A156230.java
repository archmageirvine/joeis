package irvine.oeis.a156;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A156230 Sum of the products of the digits of n and the positions of the digits m in n starting from the last digit.
 * @author Gregory Morse
 */
public class A156230 extends LambdaSequence {

  /** Construct the sequence. */
  public A156230() {
    super(1, n -> {
      long sum = 0;
      long k = n;
      for (long j = 1; k > 0; ++j, k /= 10) {
        sum += j * (k % 10);
      }
      return Z.valueOf(sum);
    });
  }
}
