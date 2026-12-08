package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171355 Number of 0..n-1 integer arrays v[1..4] of length 4 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..3.
 * distinct for k in 0..3.
 * @author Gregory Morse
 */
public class A171355 extends LambdaSequence {

  /** Construct the sequence. */
  public A171355() {
    super(1, n -> DistinctAutocorrelation.count(4, 0, Math.toIntExact(n - 1)));
  }
}
