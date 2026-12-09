package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263555 Number of (n+1) X (5+1) 0..4 arrays with each row and column divisible by 7, read as a base-5 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263555 extends ArraySelector {

  /** Construct the sequence. */
  public A263555() {
    super(1, new SpectralModularLineArray(1, 1, 1, 5, 5, 7, 0, true, 7, 0, true), 1, n -> new int[] {n + 1, 6});
  }
}
