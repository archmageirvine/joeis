package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263236 Number of (n+3)X(1+3) 0..1 arrays with each row and column not divisible by 11, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263236 extends ArraySelector {

  /** Construct the sequence. */
  public A263236() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 11, 0, false, 11, 0, false), 1, n -> new int[] {n + 3, 4});
  }
}
