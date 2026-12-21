package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332857 Number of entries in the eighth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332857 extends LambdaSequence {

  /** Construct the sequence. */
  public A332857() {
    super(8, new PermutationCycleRank(8, false)::total);
  }
}
