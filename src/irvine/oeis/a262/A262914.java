package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262914 Number of (n+1) X (5+1) 0..1 arrays with each row divisible by 3 and each column divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262914 extends ArraySelector {

  /** Construct the sequence. */
  public A262914() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 3, 0, true, 7, 0, true), 1, n -> new int[] {n + 1, 6});
  }
}
