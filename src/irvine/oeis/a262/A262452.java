package irvine.oeis.a262;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262452 Number of (n+3) X (3+3) 0..1 arrays with each row and column divisible by 15, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262452 extends ArraySelector {

  /** Construct the sequence. */
  public A262452() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 15, 0, true, 15, 0, true), 1, n -> new int[] {n + 3, 6});
  }
}
