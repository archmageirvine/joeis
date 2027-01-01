package irvine.oeis.a379;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A379590 a(n) is the number of prime divisors d of n such that 2^d - 1 is prime.
 * @author Gregory Morse
 */
public class A379590 extends LambdaSequence {

  /** Construct the sequence. */
  public A379590() {
    super(1, n -> {
      long count = 0;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        if (Z.ONE.shiftLeft(p.longValueExact()).subtract(1).isProbablePrime()) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
