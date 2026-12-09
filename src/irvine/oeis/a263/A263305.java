package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263305 Number of (2+3) X (n+3) 0..1 arrays with each row divisible by 13 and column not divisible by 13, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263305 extends ArraySelector {

  /** Construct the sequence. */
  public A263305() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 13, 0, true, 13, 0, false), 1, n -> new int[] {5, n + 3});
  }
}
