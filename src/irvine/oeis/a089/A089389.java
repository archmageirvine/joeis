package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089389 Sum of the smallest and the largest nontrivial divisor of n or 0 if n is 1 or a prime.
 * @author Gregory Morse
 */
public class A089389 extends LambdaSequence {

  /** Construct the sequence. */
  public A089389() {
    super(1, n -> {
      final long p = Functions.LPF.l(n);
      return n == 1 || p == n.longValue() ? Z.ZERO : Z.valueOf(p + n / p);
    });
  }
}
