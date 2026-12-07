package irvine.oeis.a111;

import irvine.oeis.a109.A109626;
import irvine.oeis.triangle.ArraySelector;

/**
 * A111612 Coefficient of x^12 in the series for row n of A109626.
 * @author Gregory Morse
 */
public class A111612 extends ArraySelector {

  /** Construct the sequence. */
  public A111612() {
    super(1, new A109626(), 1, n -> new int[] {n, 13});
  }
}
