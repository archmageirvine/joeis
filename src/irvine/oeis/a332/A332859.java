package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332859 Number of entries in the tenth cycles of all permutations of [n] when cycles are ordered by decreasing lengths.
 * @author Gregory Morse
 */
public class A332859 extends LambdaSequence {

  /** Construct the sequence. */
  public A332859() {
    super(10, new PermutationCycleRank(10, false)::total);
  }
}
