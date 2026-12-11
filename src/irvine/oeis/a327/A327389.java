package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327389 Maximum divisor of n that is prime or whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A327389 extends LambdaSequence {

  /** Construct the sequence. */
  public A327389() {
    super(1, n -> PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.PAIRWISE));
  }
}
