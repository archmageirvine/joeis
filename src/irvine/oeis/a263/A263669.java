package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263669 Number of (n+1)X(3+1) 0..6 arrays with each row and column divisible by 11, read as a base-7 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263669 extends ArraySelector {

  /** Construct the sequence. */
  public A263669() {
    super(1, new ModularLineArray(1, 1, 1, 7, 7, 11, 0, true, 11, 0, true), 1, n -> new int[] {n + 1, 4});
  }
}
