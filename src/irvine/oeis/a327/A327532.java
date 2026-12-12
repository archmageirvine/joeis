package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327532 Indicator function for numbers whose prime indices are relatively prime (A289509).
 * @author Gregory Morse
 */
public class A327532 extends LambdaSequence {

  /** Construct the sequence. */
  public A327532() {
    super(1, n -> Rule.RELATIVELY_PRIME.accepts(new PrimeIndexPartition(Z.valueOf(n))) ? Z.ONE : Z.ZERO);
  }
}
