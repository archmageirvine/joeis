package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205411 Number of (n+2)X6 0..2 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A205411 extends ArraySelector {

  /** Construct the sequence. */
  public A205411() {
    super(1, new MonochromaticLineArray(3, false, 2, 2), 1, n -> new int[] {n, 4});
  }
}
