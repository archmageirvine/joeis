package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263464 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with each row and column divisible by 11, read as a base-5 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263464 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263464() {
    super(1, 2, 2, 5, 5, 11, 0, true, 11, 0, true);
  }
}
