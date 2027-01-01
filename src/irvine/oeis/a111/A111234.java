package irvine.oeis.a111;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A111234 a(1)=2; thereafter a(n) = (largest proper divisor of n) + (smallest prime divisor of n).
 * @author Gregory Morse
 */
public class A111234 extends LambdaSequence {

  /** Construct the sequence. */
  public A111234() {
    super(1, n -> {
      final long p = n == 1 ? 1 : Functions.LPF.l(n);
      return Z.valueOf(n / p).add(p);
    });
  }
}
