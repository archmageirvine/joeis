package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327401 Quotient of n over the maximum divisor of n that is 1, prime, or whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A327401 extends LambdaSequence {

  /** Construct the sequence. */
  public A327401() {
    super(1, n -> Z.valueOf(n).divide(PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.PAIRWISE)));
  }
}
