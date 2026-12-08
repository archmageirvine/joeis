package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171342 Number of 1..n integer arrays v[1..5] of length 5 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..4.
 * distinct for k in 0..4.
 * @author Gregory Morse
 */
public class A171342 extends LambdaSequence {

  /** Construct the sequence. */
  public A171342() {
    super(1, n -> DistinctAutocorrelation.count(5, 1, Math.toIntExact(n)));
  }
}
