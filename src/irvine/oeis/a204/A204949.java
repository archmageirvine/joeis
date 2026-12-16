package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204949 Number of (n+2)X5 0..2 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly two different ways, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A204949 extends ArraySelector {

  /** Construct the sequence. */
  public A204949() {
    super(1, new MonochromaticLineArray(3, true, 2, 2), 1, n -> new int[] {n, 3});
  }
}
