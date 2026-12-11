package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327531 a(n) = 1 if the prime indices of n are relatively prime, otherwise a(n) = n.
 * @author Gregory Morse
 */
public class A327531 extends LambdaSequence {

  /** Construct the sequence. */
  public A327531() {
    super(1, n -> Rule.RELATIVELY_PRIME.accepts(new PrimeIndexPartition(Z.valueOf(n))) ? Z.ONE : Z.valueOf(n));
  }
}
