package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171340 Number of 1..n integer arrays v[1..3] of length 3 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..2.
 * distinct for k in 0..2.
 * @author Gregory Morse
 */
public class A171340 extends LambdaSequence {

  /** Construct the sequence. */
  public A171340() {
    super(1, n -> DistinctAutocorrelation.count(3, 1, Math.toIntExact(n)));
  }
}
