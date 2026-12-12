package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327514 Quotient of n over the maximum divisor of n that is 1, 2, or a nonprime number whose prime indices are pairwise coprime.
 * @author Gregory Morse
 */
public class A327514 extends LambdaSequence {

  /** Construct the sequence. */
  public A327514() {
    super(1, n -> Z.valueOf(n).divide(PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.PAIRWISE_OR_TWO)));
  }
}
