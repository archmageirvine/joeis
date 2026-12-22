package irvine.oeis.a236;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A236566 Number of ordered ways to write 2*n = p + q with p, q and prime(p + 2) + 2 all prime.
 * @author Gregory Morse
 */
public class A236566 extends LambdaSequence {

  /** Construct the sequence. */
  public A236566() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Functions.PRIME_PI.z(Z.TWO.multiply(n).subtract(1)).longValueExact(),
        k -> (Functions.PRIME.z(Functions.PRIME.z(k).add(2)).add(2).abs().isProbablePrime() && Z.TWO
        .multiply(n).subtract(Functions.PRIME.z(k)).abs().isProbablePrime()) ? Z.ONE : Z.ZERO));
  }
}
