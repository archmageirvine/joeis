package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263439 T(n,k)=Number of (n+1)X(k+1) 0..4 arrays with each row and column divisible by 13, read as a base-5 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263439 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263439() {
    super(1, 2, 2, 5, 5, 13, 0, true, 13, 0, true);
  }
}
