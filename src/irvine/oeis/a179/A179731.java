package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179731 Number of permutations of 1..n with the sequence of sums of 7 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179731 extends LambdaSequence {

  /** Construct the sequence. */
  public A179731() {
    super(6, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 7, 1));
  }
}
