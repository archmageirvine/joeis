package irvine.oeis.a262;

import irvine.oeis.SpectralModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262847 Number of (n+2)X(5+2) 0..1 arrays with each row divisible by 7 and column not divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262847 extends ArraySelector {

  /** Construct the sequence. */
  public A262847() {
    super(1, new SpectralModularLineArray(1, 1, 1, 2, 2, 7, 0, true, 7, 0, false), 1, n -> new int[] {n + 2, 7});
  }
}
