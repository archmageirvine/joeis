package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179727 Number of permutations of 1..n with the sequence of sums of 5 adjacent elements having exactly 4 maxima.
 * @author Gregory Morse
 */
public class A179727 extends LambdaSequence {

  /** Construct the sequence. */
  public A179727() {
    super(10, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 5, 4));
  }
}
