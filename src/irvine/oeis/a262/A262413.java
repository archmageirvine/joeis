package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262413 Number of (n+1)X(n+1) 0..1 arrays with each row divisible by 3 and column not divisible by 3, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262413 extends ArraySelector {

  /** Construct the sequence. */
  public A262413() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 3, 0, true, 3, 0, false), 1, n -> new int[] {n + 1, n + 1});
  }
}
