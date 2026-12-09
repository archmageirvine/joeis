package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelationAlphabet;

/**
 * A171358 Number of 0..n-1 integer arrays v[1..7] of length 7 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..6.
 * distinct for k in 0..6.
 * @author Gregory Morse
 */
public class A171358 extends DistinctAutocorrelationAlphabet {

  /** Construct the sequence. */
  public A171358() {
    super(7, 0);
  }
}
