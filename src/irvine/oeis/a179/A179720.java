package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179720 Number of permutations of 1..n with the sequence of sums of 4 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179720 extends LambdaSequence {

  /** Construct the sequence. */
  public A179720() {
    super(3, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 4, 1));
  }
}
