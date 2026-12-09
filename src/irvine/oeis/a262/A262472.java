package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;

/**
 * A262472 T(n,k)=Number of (n+1)X(k+1) 0..1 arrays with each row divisible by 3 and each column divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262472 extends ExchangeableModularLineArray {

  /** Construct the sequence. */
  public A262472() {
    super(1, 2, 2, 2, 2, 3, 0, true, 5, 0, true);
  }
}
