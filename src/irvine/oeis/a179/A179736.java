package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179736 Number of permutations of 1..n with the sequence of sums of 9 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179736 extends LambdaSequence {

  /** Construct the sequence. */
  public A179736() {
    super(8, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 9, 1));
  }
}
