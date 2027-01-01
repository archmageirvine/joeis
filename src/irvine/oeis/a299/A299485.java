package irvine.oeis.a299;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A299485 List of pairs (a,b) where in the n-th pair, a = number of even divisors of n and b = number of odd divisors of n.
 * @author Gregory Morse
 */
public class A299485 extends LambdaSequence {

  /** Construct the sequence. */
  public A299485() {
    super(1, n -> {
      final long k = (n + 1) / 2;
      final long odd = Functions.SIGMA0.l(k >> Long.numberOfTrailingZeros(k));
      return Z.valueOf((n & 1) == 0 ? odd : Functions.SIGMA0.l(k) - odd);
    });
  }
}
