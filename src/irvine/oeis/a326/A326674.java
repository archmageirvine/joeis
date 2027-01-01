package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326674 GCD of the set of positions of 1's in the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A326674 extends LambdaSequence {

  /** Construct the sequence. */
  public A326674() {
    super(1, n -> {
      long gcd = 0;
      for (long k = n; k != 0; k &= k - 1) {
        gcd = Functions.GCD.l(gcd, 1 + Long.numberOfTrailingZeros(k));
      }
      return Z.valueOf(gcd);
    });
  }
}
