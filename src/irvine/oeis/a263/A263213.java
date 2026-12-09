package irvine.oeis.a263;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263213 Number of (n+3)X(2+3) 0..1 arrays with each row and column not divisible by 15, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263213 extends ArraySelector {

  /** Construct the sequence. */
  public A263213() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 15, 0, false, 15, 0, false), 1, n -> new int[] {n + 3, 5});
  }
}
