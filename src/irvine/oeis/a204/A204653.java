package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204653 Number of (n+2)X4 0..3 arrays with every 3x3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A204653 extends ArraySelector {

  /** Construct the sequence. */
  public A204653() {
    super(1, new MonochromaticLineArray(4, true, 1, 8), 1, n -> new int[] {n, 2});
  }
}
