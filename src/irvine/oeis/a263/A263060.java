package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;

/**
 * A263060 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with each row and column not divisible by 3, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263060 extends ExchangeableModularLineArray {

  /** Construct the sequence. */
  public A263060() {
    super(1, 2, 2, 2, 2, 3, 0, false, 3, 0, false);
  }
}
