package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332906 Number of entries in the second cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332906 extends LambdaSequence {

  /** Construct the sequence. */
  public A332906() {
    super(2, new PermutationCycleRank(2, true)::total);
  }
}
