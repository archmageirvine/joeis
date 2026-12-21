package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332911 Number of entries in the seventh cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332911 extends LambdaSequence {

  /** Construct the sequence. */
  public A332911() {
    super(7, new PermutationCycleRank(7, true)::total);
  }
}
