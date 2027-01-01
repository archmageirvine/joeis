package irvine.oeis.a226;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A226957 Number of prime divisors p of 2n such that p-1 divides n.
 * @author Gregory Morse
 */
public class A226957 extends LambdaSequence {

  /** Construct the sequence. */
  public A226957() {
    super(1, n -> {
      long count = 0;
      for (final Z p : Jaguar.factor(Z.valueOf(n).multiply2()).toZArray()) {
        if (Z.valueOf(n).mod(p.subtract(1)).isZero()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
