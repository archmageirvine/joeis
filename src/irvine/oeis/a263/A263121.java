package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263121 Number of (n+3)X(3+3) 0..1 arrays with each row divisible by 15 and column not divisible by 15, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263121 extends ArraySelector {

  /** Construct the sequence. */
  public A263121() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 15, 0, true, 15, 0, false), 1, n -> new int[] {n + 3, 6});
  }
}
