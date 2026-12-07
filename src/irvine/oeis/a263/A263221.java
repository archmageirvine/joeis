package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263221 Number of (n+1) X (5+1) 0..2 arrays with each row and column divisible by 5, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263221 extends ArraySelector {

  /** Construct the sequence. */
  public A263221() {
    super(1, new ModularLineArray(1, 1, 1, 3, 3, 5, 0, true, 5, 0, true), 1, n -> new int[] {n + 1, 6});
  }
}
