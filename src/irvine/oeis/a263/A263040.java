package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263040 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each row and column not divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263040 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263040() {
    super(1, 3, 3, 2, 2, 5, 0, false, 5, 0, false);
  }
}
