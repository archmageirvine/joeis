package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263377 Number of (n+1)X(3+1) 0..4 arrays with each row and column divisible by 9, read as a base-5 number with top and left being the most significant digits.
 * @author Gregory Morse
 */
public class A263377 extends ArraySelector {

  /** Construct the sequence. */
  public A263377() {
    super(1, new ModularLineArray(1, 1, 1, 5, 5, 9, 0, true, 9, 0, true), 1, n -> new int[] {n + 1, 4});
  }
}
