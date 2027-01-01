package irvine.oeis.a286;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A286471 If n is noncomposite, then a(n) = 0, otherwise 1 + difference between indices of the two smallest (not necessarily distinct) prime factors of n.
 * @author Gregory Morse
 */
public class A286471 extends LambdaSequence {

  /** Construct the sequence. */
  public A286471() {
    super(1, n -> {
      final long p = Functions.LPF.l(n);
      return n == 1 || p == n ? Z.ZERO : Functions.PRIME_PI.z(Functions.LPF.l(n / p)).subtract(Functions.PRIME_PI.z(p)).add(1);
    });
  }
}
