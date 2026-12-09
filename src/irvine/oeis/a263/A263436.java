package irvine.oeis.a263;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263436 Number of (n+1)X(3+1) 0..4 arrays with each row and column divisible by 13, read as a base-5 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263436 extends ArraySelector {

  /** Construct the sequence. */
  public A263436() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 5, 5, 13, 0, true, 13, 0, true), 1, n -> new int[] {n + 1, 4});
  }
}
