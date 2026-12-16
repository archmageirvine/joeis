package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204942 Number of (n+2)X4 0..2 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly one way, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A204942 extends ArraySelector {

  /** Construct the sequence. */
  public A204942() {
    super(1, new MonochromaticLineArray(3, false, 1, 1), 1, n -> new int[] {n, 2});
  }
}
