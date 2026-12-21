package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332855 Number of entries in the sixth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332855 extends LambdaSequence {

  /** Construct the sequence. */
  public A332855() {
    super(6, new PermutationCycleRank(6, false)::total);
  }
}
