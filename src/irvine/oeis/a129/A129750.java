package irvine.oeis.a129;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A129750 Absolute difference of final digits of consecutive primes.
 * @author Gregory Morse
 */
public class A129750 extends LambdaSequence {

  /** Construct the sequence. */
  public A129750() {
    super(1, n ->
      Functions.PRIME.z(Z.valueOf(n).add(1)).mod(Z.valueOf(10)).subtract(Functions.PRIME.z(n)
        .mod(Z.valueOf(10))).abs());
  }
}
