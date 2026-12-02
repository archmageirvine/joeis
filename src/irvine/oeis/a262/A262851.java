package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262851 Number of (2+2)X(n+2) 0..1 arrays with each row divisible by 7 and column not divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262851 extends ArraySelector {

  /** Construct the sequence. */
  public A262851() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 7, 0, true, 7, 0, false), 1, n -> new int[] {4, n + 2});
  }
}
