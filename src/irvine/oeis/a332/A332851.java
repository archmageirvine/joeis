package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332851 Number of entries in the second cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332851 extends LambdaSequence {

  /** Construct the sequence. */
  public A332851() {
    super(2, new PermutationCycleRank(2, false)::total);
  }
}
