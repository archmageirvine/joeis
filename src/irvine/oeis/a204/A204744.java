package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204744 Number of (n+2) X 6 0..2 arrays with every 3 X 3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly one way, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A204744 extends ArraySelector {

  /** Construct the sequence. */
  public A204744() {
    super(1, new MonochromaticLineArray(3, true, 1, 1), 1, n -> new int[] {n, 4});
  }
}
