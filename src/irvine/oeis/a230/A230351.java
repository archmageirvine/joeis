package irvine.oeis.a230;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A230351 Number of ordered ways to write n = p + q  (q &gt; 0) with p, 2*p^2 - 1 and 2*q^2 - 1 all prime.
 * @author Gregory Morse
 */
public class A230351 extends LambdaSequence {

  /** Construct the sequence. */
  public A230351() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.valueOf(n).subtract(1)).longValueExact(),
        i -> (Functions.PRIME.z(i).square().multiply(2).subtract(1).isProbablePrime() && Z.valueOf(n)
        .subtract(Functions.PRIME.z(i)).square().multiply(2)
        .subtract(1).isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
