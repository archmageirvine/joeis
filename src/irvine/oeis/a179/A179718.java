package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179718 Number of permutations of 1..n with the sequence of sums of 3 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179718 extends LambdaSequence {

  /** Construct the sequence. */
  public A179718() {
    super(6, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 3, 3));
  }
}
