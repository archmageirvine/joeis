package irvine.oeis.a363;

import java.util.HashMap;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363320 a(n) is the product of the frequencies of the distinct values obtained when the Euler totient function is applied to the divisors of n.
 * @author Gregory Morse
 */
public class A363320 extends LambdaSequence {

  /** Construct the sequence. */
  public A363320() {
    super(1, n -> {
      final HashMap<Z, Integer> counts = new HashMap<>();
      for (final Z d : Jaguar.factor(n).divisors()) {
        counts.merge(Functions.PHI.z(d), 1, Integer::sum);
      }
      Z prod = Z.ONE;
      for (final int count : counts.values()) {
        prod = prod.multiply(count);
      }
      return prod;
    });
  }
}
