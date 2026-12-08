package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179729 Number of permutations of 1..n with the sequence of sums of 6 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179729 extends LambdaSequence {

  /** Construct the sequence. */
  public A179729() {
    super(7, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 6, 2));
  }
}
