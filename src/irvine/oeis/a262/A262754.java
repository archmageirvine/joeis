package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262754 Number of (n+2)X(3+2) 0..1 arrays with each row divisible by 5 and each column divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262754 extends ArraySelector {

  /** Construct the sequence. */
  public A262754() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 5, 0, true, 7, 0, true), 1, n -> new int[] {n + 2, 5});
  }
}
