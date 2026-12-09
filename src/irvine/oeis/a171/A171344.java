package irvine.oeis.a171;

import irvine.oeis.DistinctAutocorrelationAlphabet;

/**
 * A171344 Number of 1..n integer arrays v[1..7] of length 7 with all autocorrelation values sum(i){v[i]*v[i-k]} distinct for k in 0..6.
 * distinct for k in 0..6.
 * @author Gregory Morse
 */
public class A171344 extends DistinctAutocorrelationAlphabet {

  /** Construct the sequence. */
  public A171344() {
    super(7, 1);
  }
}
