package irvine.oeis.a262;

import irvine.oeis.SpectralModularLineArray;

/**
 * A262759 T(n,k) = Number of (n+2) X (k+2) 0..1 arrays with each row divisible by 5 and each column divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262759 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A262759() {
    super(1, 3, 3, 2, 2, 5, 0, true, 7, 0, true);
  }
}
