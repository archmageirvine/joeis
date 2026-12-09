package irvine.oeis.a348;

import irvine.oeis.FilterSequence;

/**
 * A348827 Nonsquare numbers k such that the denominator of the harmonic mean of the divisors of k is larger than 2*k.
 * 2*k.
 * @author Gregory Morse
 */
public class A348827 extends FilterSequence {

  /** Construct the sequence. */
  public A348827() {
    super(1, new A348826(), n -> !n.isSquare());
  }
}
