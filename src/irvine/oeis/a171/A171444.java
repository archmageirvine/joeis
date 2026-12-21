package irvine.oeis.a171;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A171444 Sum of three consecutive reversed primes.
 * @author Gregory Morse
 */
public class A171444 extends LambdaSequence {

  /** Construct the sequence. */
  public A171444() {
    super(1, n ->
      Functions.REVERSE.z(10, Functions.PRIME.z(n)).add(Functions.REVERSE.z(10,
        Functions.PRIME.z(Z.valueOf(n).add(1)))).add(Functions.REVERSE.z(10,
        Functions.PRIME.z(Z.valueOf(n).add(2)))));
  }
}
