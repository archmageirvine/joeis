package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262920 Number of (6+1)X(n+1) 0..1 arrays with each row divisible by 3 and each column divisible by 7, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262920 extends ArraySelector {

  /** Construct the sequence. */
  public A262920() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 3, 0, true, 7, 0, true), 1, n -> new int[] {7, n + 1});
  }
}
