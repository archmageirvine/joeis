package irvine.oeis.a262;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262764 Number of (7+2)X(n+2) 0..1 arrays with each row divisible by 5 and each column divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262764 extends ArraySelector {

  /** Construct the sequence. */
  public A262764() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 5, 0, true, 7, 0, true), 1, n -> new int[] {9, n + 2});
  }
}
