package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;

/**
 * A263373 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with each row and column divisible by 7, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263373 extends SpectralModularLineArray {

  /** Construct the sequence. */
  public A263373() {
    super(1, 2, 2, 3, 3, 7, 0, true, 7, 0, true);
  }
}
