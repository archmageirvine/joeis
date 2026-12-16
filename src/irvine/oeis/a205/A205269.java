package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205269 Number of (n+2)X6 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A205269 extends ArraySelector {

  /** Construct the sequence. */
  public A205269() {
    super(1, new MonochromaticLineArray(2, false, 1, 7), 1, n -> new int[] {n, 4});
  }
}
