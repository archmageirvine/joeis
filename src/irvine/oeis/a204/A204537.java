package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204537 Number of (n+2) X 6 0..3 arrays with every 3 X 3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A204537 extends ArraySelector {

  /** Construct the sequence. */
  public A204537() {
    super(1, new MonochromaticLineArray(4, false, 2, 2), 1, n -> new int[] {n, 4});
  }
}
