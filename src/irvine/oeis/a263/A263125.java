package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263125 Number of (1+3)X(n+3) 0..1 arrays with each row divisible by 15 and column not divisible by 15, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263125 extends ArraySelector {

  /** Construct the sequence. */
  public A263125() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 15, 0, true, 15, 0, false), 1, n -> new int[] {4, n + 3});
  }
}
