package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179737 Number of permutations of 1..n with the sequence of sums of 9 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179737 extends LambdaSequence {

  /** Construct the sequence. */
  public A179737() {
    super(10, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 9, 2));
  }
}
