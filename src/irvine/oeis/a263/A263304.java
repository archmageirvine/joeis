package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263304 Number of (1+3)X(n+3) 0..1 arrays with each row divisible by 13 and column not divisible by 13, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263304 extends ArraySelector {

  /** Construct the sequence. */
  public A263304() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 13, 0, true, 13, 0, false), 1, n -> new int[] {4, n + 3});
  }
}
