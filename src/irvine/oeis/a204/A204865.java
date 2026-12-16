package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204865 Number of (n+2) X 8 0..1 arrays with every 3 X 3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly two different ways, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A204865 extends ArraySelector {

  /** Construct the sequence. */
  public A204865() {
    super(1, new MonochromaticLineArray(2, true, 2, 2), 1, n -> new int[] {n, 6});
  }
}
