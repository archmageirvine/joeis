package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171343 Number of 1..n integer arrays v[1..6] of length 6 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..5.
 * distinct for k in 0..5.
 * @author Gregory Morse
 */
public class A171343 extends LambdaSequence {

  /** Construct the sequence. */
  public A171343() {
    super(1, n -> DistinctAutocorrelation.count(6, 1, Math.toIntExact(n)));
  }
}
