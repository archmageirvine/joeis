package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183818 1/81 the number of (n+1)X8 0..2 arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183818 extends ArraySelector {

  /** Construct the sequence. */
  public A183818() {
    super(1, new NonreflectingBlockArray(3), 1, n -> new int[] {n + 1, 8});
  }
}
