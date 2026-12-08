package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171341 Number of 1..n integer arrays v[1..4] of length 4 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..3.
 * distinct for k in 0..3.
 * @author Gregory Morse
 */
public class A171341 extends LambdaSequence {

  /** Construct the sequence. */
  public A171341() {
    super(1, n -> DistinctAutocorrelation.count(4, 1, Math.toIntExact(n)));
  }
}
