package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;

/**
 * A263913 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each row and column modulo 3 equal to 1, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263913 extends ModularLineArray {

  /** Construct the sequence. */
  public A263913() {
    super(1, 3, 3, 2, 2, 3, 1, true, 3, 1, true);
  }
}
