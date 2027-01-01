package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A361733 Length of the Collatz (3x + 1) trajectory from k = 10^n - 1 to a term less than k, or -1 if the trajectory never goes below k.
 * @author Gregory Morse
 */
public class A361733 extends LambdaSequence {

  /** Construct the sequence. */
  public A361733() {
    super(1, n -> {
      final Z start = Z.TEN.pow(n).subtract(1);
      Z x = start;
      long len = 1;
      while (x.compareTo(start) >= 0) {
        x = Functions.COLLATZ.z(x);
        ++len;
      }
      return Z.valueOf(len);
    });
  }
}
