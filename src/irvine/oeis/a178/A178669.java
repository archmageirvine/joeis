package irvine.oeis.a178;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A178669 The number of permutations of [n] with 2 cycles of length 2.
 * @author Gregory Morse
 */
public class A178669 extends LambdaSequence {

  /** Construct the sequence. */
  public A178669() {
    super(3, n -> n < 4 ? Z.ZERO : Binomial.binomial(n, 4)
      .multiply(3).multiply(PermutationCycleCounter.withoutLength(Math.toIntExact(n - 4), 2)));
  }
}
