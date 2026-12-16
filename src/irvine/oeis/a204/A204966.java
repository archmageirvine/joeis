package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204966 Number of (n+2)X5 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally at least two different ways, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A204966 extends ArraySelector {

  /** Construct the sequence. */
  public A204966() {
    super(1, new MonochromaticLineArray(2, true, 2, 8), 1, n -> new int[] {n, 3});
  }
}
