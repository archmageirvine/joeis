package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204523 Number of (n+2) X 4 0..3 arrays with every 3 X 3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly one way, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A204523 extends ArraySelector {

  /** Construct the sequence. */
  public A204523() {
    super(1, new MonochromaticLineArray(4, true, 1, 1), 1, n -> new int[] {n, 2});
  }
}
