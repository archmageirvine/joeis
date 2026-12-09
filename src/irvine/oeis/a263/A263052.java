package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263052 Number of (n+1)X(n+1) 0..1 arrays with each row and column not divisible by 3, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263052 extends ArraySelector {

  /** Construct the sequence. */
  public A263052() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 3, 0, false, 3, 0, false), 1, n -> new int[] {n + 1, n + 1});
  }
}
