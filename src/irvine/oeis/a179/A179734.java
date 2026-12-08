package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179734 Number of permutations of 1..n with the sequence of sums of 8 adjacent elements having exactly 1 maximum.
 * @author Gregory Morse
 */
public class A179734 extends LambdaSequence {

  /** Construct the sequence. */
  public A179734() {
    super(7, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 8, 1));
  }
}
