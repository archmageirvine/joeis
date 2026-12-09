package irvine.oeis.a262;

import irvine.oeis.ExchangeableModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262325 Number of (n+1)X(n+1) 0..1 arrays with each row and column divisible by 3, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262325 extends ArraySelector {

  /** Construct the sequence. */
  public A262325() {
    super(1, new ExchangeableModularLineArray(1, 1, 1, 2, 2, 3, 0, true, 3, 0, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
