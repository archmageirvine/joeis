package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179721 Number of permutations of 1..n with the sequence of sums of 4 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179721 extends LambdaSequence {

  /** Construct the sequence. */
  public A179721() {
    super(5, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 4, 2));
  }
}
