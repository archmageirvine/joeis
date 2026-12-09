package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262792 Number of (n+2)X(5+2) 0..1 arrays with each row divisible by 5 and column not divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262792 extends ArraySelector {

  /** Construct the sequence. */
  public A262792() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 5, 0, true, 5, 0, false), 1, n -> new int[] {n + 2, 7});
  }
}
