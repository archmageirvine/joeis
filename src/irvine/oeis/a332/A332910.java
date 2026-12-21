package irvine.oeis.a332;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationCycleRank;

/**
 * A332910 Number of entries in the sixth cycles of all permutations of [n] when cycles are ordered by increasing lengths.
 * @author Gregory Morse
 */
public class A332910 extends LambdaSequence {

  /** Construct the sequence. */
  public A332910() {
    super(6, new PermutationCycleRank(6, true)::total);
  }
}
