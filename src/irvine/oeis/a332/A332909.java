package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332909 Number of entries in the fifth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332909 extends LambdaSequence {

  /** Construct the sequence. */
  public A332909() {
    super(5, new PermutationCycleRank(5, true)::total);
  }
}
