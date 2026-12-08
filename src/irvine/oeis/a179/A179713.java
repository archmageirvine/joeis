package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179713 Number of permutations of 1..n with the sequence of sums of 2 adjacent elements having exactly 4 maxima.
 * @author Gregory Morse
 */
public class A179713 extends LambdaSequence {

  /** Construct the sequence. */
  public A179713() {
    super(7, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 2, 4));
  }
}
