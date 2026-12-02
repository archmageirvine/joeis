package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263115 Number of (n+2)X(3+2) 0..1 arrays with each row and column not divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263115 extends ArraySelector {

  /** Construct the sequence. */
  public A263115() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 7, 0, false, 7, 0, false), 1, n -> new int[] {n + 2, 5});
  }
}
