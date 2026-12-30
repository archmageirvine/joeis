package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A324291 Product prime(1+((n-1) mod (p-1))), where p ranges over distinct prime divisors of n.
 * @author Gregory Morse
 */
public class A324291 extends LambdaSequence {

  /** Construct the sequence. */
  public A324291() {
    super(1, n -> {
      Z prod = Z.ONE;
      for (final Z p : Jaguar.factor(n).toZArray()) {
        prod = prod.multiply(Functions.PRIME.z(1 + (n - 1) % (p.longValue() - 1)));
      }
      return prod;
    });
  }
}
