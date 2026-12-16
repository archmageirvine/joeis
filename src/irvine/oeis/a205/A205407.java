package irvine.oeis.a205;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205407 Number of (n+2)X(n+2) 0..2 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A205407 extends ArraySelector {

  /** Construct the sequence. */
  public A205407() {
    super(1, new MonochromaticLineArray(3, false, 2, 2), 1, n -> new int[] {n, n});
  }
}
