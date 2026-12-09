package irvine.oeis.a262;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262822 Number of (3+3)X(n+3) 0..1 arrays with each row divisible by 9 and column not divisible by 9, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262822 extends ArraySelector {

  /** Construct the sequence. */
  public A262822() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 9, 0, true, 9, 0, false), 1, n -> new int[] {6, n + 3});
  }
}
