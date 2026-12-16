package irvine.oeis.a206;

import irvine.oeis.MonochromaticLineArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206651 Number of (n+2)X(n+2) 0..1 arrays with every 3X3 subblock having three equal elements in a row horizontally, vertically or nw-to-se diagonally exactly two ways, and new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A206651 extends ArraySelector {

  /** Construct the sequence. */
  public A206651() {
    super(1, new MonochromaticLineArray(2, false, 2, 2), 1, n -> new int[] {n, n});
  }
}
