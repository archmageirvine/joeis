package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263195 Number of (n+3)X(1+3) 0..1 arrays with each row and column not divisible by 13, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263195 extends ArraySelector {

  /** Construct the sequence. */
  public A263195() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 13, 0, false, 13, 0, false), 1, n -> new int[] {n + 3, 4});
  }
}
