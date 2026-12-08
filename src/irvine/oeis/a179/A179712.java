package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179712 Number of permutations of 1..n with the sequence of sums of 2 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179712 extends LambdaSequence {

  /** Construct the sequence. */
  public A179712() {
    super(5, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 2, 3));
  }
}
