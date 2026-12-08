package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelation;
import irvine.oeis.LambdaSequence;

/**
 * A171354 Number of 0..n-1 integer arrays v[1..3] of length 3 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..2.
 * distinct for k in 0..2.
 * @author Gregory Morse
 */
public class A171354 extends LambdaSequence {

  /** Construct the sequence. */
  public A171354() {
    super(1, n -> DistinctAutocorrelation.count(3, 0, Math.toIntExact(n - 1)));
  }
}
