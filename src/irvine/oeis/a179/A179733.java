package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179733 Number of permutations of 1..n with the sequence of sums of 7 adjacent elements having exactly 3 maxima.
 * @author Gregory Morse
 */
public class A179733 extends LambdaSequence {

  /** Construct the sequence. */
  public A179733() {
    super(10, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 7, 3));
  }
}
