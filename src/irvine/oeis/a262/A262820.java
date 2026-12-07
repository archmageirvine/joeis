package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262820 Number of (1+3)X(n+3) 0..1 arrays with each row divisible by 9 and column not divisible by 9, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262820 extends ArraySelector {

  /** Construct the sequence. */
  public A262820() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 9, 0, true, 9, 0, false), 1, n -> new int[] {4, n + 3});
  }
}
