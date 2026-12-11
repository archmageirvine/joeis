package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors;
import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327529 Maximum divisor of n that is 1 or whose prime indices are relatively prime.
 * @author Gregory Morse
 */
public class A327529 extends LambdaSequence {

  /** Construct the sequence. */
  public A327529() {
    super(1, n -> PrimeIndexDivisors.maximum(Z.valueOf(n), Rule.RELATIVELY_PRIME));
  }
}
