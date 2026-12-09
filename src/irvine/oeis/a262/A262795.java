package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;

/**
 * A262795 T(n,k)=Number of (n+2)X(k+2) 0..1 arrays with each row divisible by 5 and column not divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262795 extends ExchangeableModularLineArray {

  /** Construct the sequence. */
  public A262795() {
    super(1, 3, 3, 2, 2, 5, 0, true, 5, 0, false);
  }
}
