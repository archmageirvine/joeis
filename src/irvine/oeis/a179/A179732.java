package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179732 Number of permutations of 1..n with the sequence of sums of 7 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179732 extends LambdaSequence {

  /** Construct the sequence. */
  public A179732() {
    super(8, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 7, 2));
  }
}
