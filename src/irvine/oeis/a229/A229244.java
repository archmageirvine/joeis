package irvine.oeis.a229;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A229244 Number of n-permutations such that at least one cycle has size ceiling(n/2).
 * @author Gregory Morse
 */
public class A229244 extends LambdaSequence {

  /** Construct the sequence. */
  public A229244() {
    super(1, n -> Functions.FACTORIAL.z(n)
      .subtract(PermutationCycleCounter.withoutLength(Math.toIntExact(n), Math.toIntExact((n + 1) / 2))));
  }
}
