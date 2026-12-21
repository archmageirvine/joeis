package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332913 Number of entries in the ninth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332913 extends LambdaSequence {

  /** Construct the sequence. */
  public A332913() {
    super(9, new PermutationCycleRank(9, true)::total);
  }
}
