package irvine.oeis.a393;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleCounter;

/**
 * A393583 Number of permutations of [n] having exactly one cycle length whose multiplicity equals its length.
 * @author Gregory Morse
 */
public class A393583 extends LambdaSequence {

  /** Construct the sequence. */
  public A393583() {
    this(new PermutationCycleCounter((k, j) -> k == j ? 1 : 0, true));
  }

  private A393583(final PermutationCycleCounter counter) {
    super(0, n -> counter.count(Math.toIntExact(n)));
  }
}
