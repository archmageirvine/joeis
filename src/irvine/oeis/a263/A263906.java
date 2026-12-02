package irvine.oeis.a263;

import irvine.oeis.ModularLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A263906 Number of (n+2)X(n+2) 0..1 arrays with each row and column modulo 3 equal to 1, read as a binary number with top and left being the most significant bits.
 * @author Gregory Morse
 */
public class A263906 extends ArraySelector {

  /** Construct the sequence. */
  public A263906() {
    super(1, new ModularLineArray(1, 1, 1, 2, 2, 3, 1, true, 3, 1, true), 1, n -> new int[] {n + 2, n + 2});
  }
}
