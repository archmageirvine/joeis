package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230241 Number of ways to write n = p + q with p, 3*p - 10 and (p-1)*q - 1 all prime, where q is a positive integer.
 * @author Gregory Morse
 */
public class A230241 extends LambdaSequence {

  /** Construct the sequence. */
  public A230241() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        i -> (Functions.PRIME.z(i).multiply(3).subtract(10).isProbablePrime() && Functions.PRIME.z(i)
        .subtract(1).multiply(Z.valueOf(n).subtract(Functions.PRIME.z(i)))
        .subtract(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
