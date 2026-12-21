package irvine.oeis.a359;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a226.A226388;

/**
 * A359951 Number of permutations of [n] such that the GCD of the cycle lengths is a prime.
 * @author Gregory Morse
 */
public class A359951 extends A226388 {

  /** Construct the sequence. */
  public A359951() {
    super(1, k -> {
      long sum = 0;
      for (final Z p : Jaguar.factor(k).toZArray()) {
        sum += Functions.MOBIUS.l(k / p.longValueExact());
      }
      return sum;
    });
  }
}
