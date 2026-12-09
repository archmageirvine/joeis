package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263333 T(n,k)=Number of (n+2)X(k+2) 0..2 arrays with each row and column divisible by 11, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263333 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263333() {
    super(1, 3, 3, 3, 3, 11, 0, true, 11, 0, true);
  }
}
