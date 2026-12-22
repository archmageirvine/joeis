package irvine.oeis.a305;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305900 Filter sequence for a(primes &gt; 3) = constant sequences.
 * @author Gregory Morse
 */
public class A305900 extends LambdaSequence {

  /** Construct the sequence. */
  public A305900() {
    super(1, n ->
      (Z.valueOf(n)
        .compareTo(Z.FIVE) <= 0) ? Z.valueOf(n) : (Z.valueOf(n).isProbablePrime() ? Z.FIVE : Z.THREE
        .add(n).subtract(Functions.PRIME_PI.z(n))));
  }
}
