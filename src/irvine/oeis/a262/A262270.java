package irvine.oeis.a262;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A262270 Number of (n+2)X(4+2) 0..1 arrays with each row and column divisible by 5, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A262270 extends ArraySelector {

  /** Construct the sequence. */
  public A262270() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 5, 0, true, 5, 0, true), 1, n -> new int[] {n + 2, 6});
  }
}
