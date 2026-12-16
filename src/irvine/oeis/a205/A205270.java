package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205270 Number of (n+2)X7 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A205270 extends ArraySelector {

  /** Construct the sequence. */
  public A205270() {
    super(1, new MonochromaticLineArray(2, false, 1, 7), 1, n -> new int[] {n, 5});
  }
}
