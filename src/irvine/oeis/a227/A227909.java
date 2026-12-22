package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A227909 Number of ways to write 2*n = p + q with p, q and (p-1)*(q+1) - 1 all prime.
 * @author Gregory Morse
 */
public class A227909 extends LambdaSequence {

  /** Construct the sequence. */
  public A227909() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n).subtract(2)).longValueExact(),
        i -> (Z.TWO.multiply(n).subtract(Functions.PRIME.z(i)).isProbablePrime() && Functions.PRIME.z(i)
        .subtract(1).multiply(Z.TWO.multiply(n).subtract(Functions.PRIME.z(i)).add(1))
        .subtract(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
