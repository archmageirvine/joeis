package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332853 Number of entries in the fourth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332853 extends LambdaSequence {

  /** Construct the sequence. */
  public A332853() {
    super(4, new PermutationCycleRank(4, false)::total);
  }
}
