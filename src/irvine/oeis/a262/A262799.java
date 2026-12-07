package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262799 Number of (4+2)X(n+2) 0..1 arrays with each row divisible by 5 and column not divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262799 extends ArraySelector {

  /** Construct the sequence. */
  public A262799() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 5, 0, true, 5, 0, false), 1, n -> new int[] {6, n + 2});
  }
}
