package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332852 Number of entries in the third cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332852 extends LambdaSequence {

  /** Construct the sequence. */
  public A332852() {
    super(3, new PermutationCycleRank(3, false)::total);
  }
}
