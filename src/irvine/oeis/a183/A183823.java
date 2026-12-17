package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183823 1/256 the number of (n+1)X5 0..3 arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183823 extends ArraySelector {

  /** Construct the sequence. */
  public A183823() {
    super(1, new NonreflectingBlockArray(4), 1, n -> new int[] {n + 1, 5});
  }
}
