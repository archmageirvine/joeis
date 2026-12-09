package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263336 Number of (n+2)X(3+2) 0..2 arrays with each row and column divisible by 13, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263336 extends ArraySelector {

  /** Construct the sequence. */
  public A263336() {
    super(1, new SpectralModularLineArray(1, 1, 1, 3, 3, 13, 0, true, 13, 0, true), 1, n -> new int[] {n + 2, 5});
  }
}
