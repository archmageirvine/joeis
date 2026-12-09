package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263365 Number of (n+1)X(n+1) 0..2 arrays with each row and column divisible by 7, read as a base-3 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263365 extends ArraySelector {

  /** Construct the sequence. */
  public A263365() {
    super(1, new SpectralModularLineArray(1, 1, 1, 3, 3, 7, 0, true, 7, 0, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
