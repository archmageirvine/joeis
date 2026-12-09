package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;

/**
 * A262420 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with each row divisible by 3 and column not divisible by 3, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262420 extends ExchangeableModularLineArray {

  /** Construct the sequence. */
  public A262420() {
    super(1, 2, 2, 2, 2, 3, 0, true, 3, 0, false);
  }
}
