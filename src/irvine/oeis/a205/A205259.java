package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205259 Number of (n+2)X5 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A205259 extends ArraySelector {

  /** Construct the sequence. */
  public A205259() {
    super(1, new MonochromaticLineArray(2, true, 1, 8), 1, n -> new int[] {n, 3});
  }
}
