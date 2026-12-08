package irvine.oeis.a179;

import irvine.oeis.LambdaSequence;
import irvine.oeis.PermutationWindowPeaks;

/**
 * A179711 Number of permutations of 1..n with the sequence of sums of 2 adjacent elements having exactly 2 maxima.
 * @author Gregory Morse
 */
public class A179711 extends LambdaSequence {

  /** Construct the sequence. */
  public A179711() {
    super(3, n -> PermutationWindowPeaks.count(Math.toIntExact(n), 2, 2));
  }
}
