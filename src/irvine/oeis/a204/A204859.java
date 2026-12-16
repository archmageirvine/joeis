package irvine.oeis.a204;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A204859 Number of (n+2)X(n+2) 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically, diagonally or antidiagonally exactly two different ways, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A204859 extends ArraySelector {

  /** Construct the sequence. */
  public A204859() {
    super(1, new MonochromaticLineArray(2, true, 2, 2), 1, n -> new int[] {n, n});
  }
}
