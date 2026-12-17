package irvine.oeis.a183;

import irvine.oeis.array.NonreflectingBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183820 1/256 the number of (n+1)X(n+1) 0..3 arrays with no 2X2 subblock being a reflection across the shared element pair of any horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A183820 extends ArraySelector {

  /** Construct the sequence. */
  public A183820() {
    super(1, new NonreflectingBlockArray(4), 1, n -> new int[] {n + 1, n + 1});
  }
}
