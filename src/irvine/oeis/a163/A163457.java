package irvine.oeis.a163;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A163457 a(n) = the smallest divisor of n such that this and all greater divisors of n are non-coprime to each other.
 * @author Gregory Morse
 */
public class A163457 extends LambdaSequence {

  /** Construct the sequence. */
  public A163457() {
    super(2, n -> {
      final Z[] d = Jaguar.factor(n).divisorsSorted();
      for (int k = d.length - 2; k >= 0; --k) {
        for (int j = k + 1; j < d.length; ++j) {
          if (d[k].gcd(d[j]).isOne()) {
            return d[k + 1];
          }
        }
      }
      throw new IllegalStateException();
    });
  }
}
