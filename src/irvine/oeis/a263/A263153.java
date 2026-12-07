package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263153 Number of (n+3)X(1+3) 0..1 arrays with each row and column not divisible by 9, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263153 extends ArraySelector {

  /** Construct the sequence. */
  public A263153() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 9, 0, false, 9, 0, false), 1, n -> new int[] {n + 3, 4});
  }
}
