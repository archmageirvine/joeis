package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;

/**
 * A263117 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each row and column not divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263117 extends ExchangeableModularLineArray {

  /** Construct the sequence. */
  public A263117() {
    super(1, 3, 3, 2, 2, 7, 0, false, 7, 0, false);
  }
}
