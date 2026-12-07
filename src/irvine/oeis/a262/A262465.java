package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262465 Number of (n+1) X (n+1) 0..1 arrays with each row divisible by 3 and each column divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262465 extends ArraySelector {

  /** Construct the sequence. */
  public A262465() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 3, 0, true, 5, 0, true), 1, n -> new int[] {n + 1, n + 1});
  }
}
