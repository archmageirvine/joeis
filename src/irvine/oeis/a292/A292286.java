package irvine.oeis.a292;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292286 a(n) = k if the product of the divisors of n is n^k for some integer k, or -1 if no such k exists. For the ambiguous case, define a(1) = 0.
 * @author Gregory Morse
 */
public class A292286 extends LambdaSequence {

  /** Construct the sequence. */
  public A292286() {
    super(1, n -> {
      final long tau = Functions.SIGMA0.l(n);
      return n == 1 ? Z.ZERO : Z.valueOf((tau & 1) == 0 ? tau / 2 : -1);
    });
  }
}
