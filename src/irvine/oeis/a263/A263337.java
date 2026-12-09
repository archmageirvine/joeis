package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263337 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with each row and column divisible by 13, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263337 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263337() {
    super(1, 3, 3, 3, 3, 13, 0, true, 13, 0, true);
  }
}
