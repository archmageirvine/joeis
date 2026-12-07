package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263289 Number of (1+3)X(n+3) 0..1 arrays with each row divisible by 11 and column not divisible by 11, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263289 extends ArraySelector {

  /** Construct the sequence. */
  public A263289() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 11, 0, true, 11, 0, false), 1, n -> new int[] {4, n + 3});
  }
}
